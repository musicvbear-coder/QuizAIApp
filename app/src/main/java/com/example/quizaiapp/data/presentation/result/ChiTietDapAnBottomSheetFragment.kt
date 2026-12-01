package com.example.quizaiapp.data.presentation.result

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.quizaiapp.R
import com.example.quizaiapp.data.local.KetNoiCoSoDuLieu
import com.example.quizaiapp.data.local.entity.ChiTietCauHoiAi
import com.example.quizaiapp.data.presentation.quizz.GiaSuAiBottomSheetFragment
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.coroutines.launch

class ChiTietDapAnBottomSheetFragment : BottomSheetDialogFragment() {

    private var idDeThi: String = ""
    private var userAnswersList: ArrayList<String> = arrayListOf()

    companion object {
        fun newInstance(idDeThi: String, userAnswers: ArrayList<String> = arrayListOf()): ChiTietDapAnBottomSheetFragment {
            val fragment = ChiTietDapAnBottomSheetFragment()
            val args = Bundle().apply {
                putString("EXTRA_ID_DE_THI", idDeThi)
                putStringArrayList("EXTRA_USER_ANSWERS", userAnswers)
            }
            fragment.arguments = args
            return fragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        idDeThi = arguments?.getString("EXTRA_ID_DE_THI") ?: ""
        userAnswersList = arguments?.getStringArrayList("EXTRA_USER_ANSWERS") ?: arrayListOf()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.dialog_chi_tiet_dap_an, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnCloseDetail = view.findViewById<ImageView>(R.id.btnCloseDetail)
        val rvAnswerDetails = view.findViewById<RecyclerView>(R.id.rvAnswerDetails)
        btnCloseDetail.setOnClickListener { dismiss() }

        rvAnswerDetails.layoutManager = LinearLayoutManager(requireContext())

        val db = KetNoiCoSoDuLieu.layInstance(requireContext().applicationContext)
        viewLifecycleOwner.lifecycleScope.launch {
            val questions = db.truyVanDeThiDao().layDanhSachCauHoiTheoDeThi(idDeThi)
            rvAnswerDetails.adapter = AnswerDetailAdapter(questions, userAnswersList) { cauHoi ->
                val dialog = GiaSuAiBottomSheetFragment.newInstance(
                    cauHoi.noiDungCauHoi,
                    cauHoi.phuongAnA,
                    cauHoi.phuongAnB,
                    cauHoi.phuongAnC,
                    cauHoi.phuongAnD,
                    cauHoi.dapAnChinhXac,
                    cauHoi.loiGiaiThich
                )
                dialog.show(parentFragmentManager, "GiaSuAiBottomSheet")
            }
        }
    }

    private class AnswerDetailAdapter(
        private val list: List<ChiTietCauHoiAi>,
        private val userAnswers: List<String>,
        private val onHoiGiaSuClick: (ChiTietCauHoiAi) -> Unit
    ) : RecyclerView.Adapter<AnswerDetailAdapter.VH>() {

        class VH(v: View) : RecyclerView.ViewHolder(v) {
            val tvQuestionNumber: TextView = v.findViewById(R.id.tvQuestionNumber)
            val tvStatusBadge: TextView = v.findViewById(R.id.tvStatusBadge)
            val tvQuestion: TextView = v.findViewById(R.id.tvQuestionContent)

            val layoutA: LinearLayout = v.findViewById(R.id.layoutOptionA)
            val circleA: TextView = v.findViewById(R.id.tvCircleA)
            val tvA: TextView = v.findViewById(R.id.tvOptionA)

            val layoutB: LinearLayout = v.findViewById(R.id.layoutOptionB)
            val circleB: TextView = v.findViewById(R.id.tvCircleB)
            val tvB: TextView = v.findViewById(R.id.tvOptionB)

            val layoutC: LinearLayout = v.findViewById(R.id.layoutOptionC)
            val circleC: TextView = v.findViewById(R.id.tvCircleC)
            val tvC: TextView = v.findViewById(R.id.tvOptionC)

            val layoutD: LinearLayout = v.findViewById(R.id.layoutOptionD)
            val circleD: TextView = v.findViewById(R.id.tvCircleD)
            val tvD: TextView = v.findViewById(R.id.tvOptionD)

            val tvExplanation: TextView = v.findViewById(R.id.tvExplanation)
            val btnAskAiItem: Button = v.findViewById(R.id.btnAskAiItem)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_chi_tiet_dap_an, parent, false)
            return VH(view)
        }

        override fun onBindViewHolder(holder: VH, position: Int) {
            val item = list[position]
            val userAns = userAnswers.getOrNull(position)?.uppercase() ?: ""
            val correctAns = item.dapAnChinhXac.uppercase()

            holder.tvQuestionNumber.text = "Câu ${position + 1}"
            holder.tvQuestion.text = item.noiDungCauHoi
            holder.tvA.text = item.phuongAnA
            holder.tvB.text = item.phuongAnB
            holder.tvC.text = item.phuongAnC
            holder.tvD.text = item.phuongAnD

            val isCorrect = userAns.isNotEmpty() && userAns == correctAns

            if (userAns.isEmpty()) {
                holder.tvStatusBadge.text = "⚪ CHƯA LÀM"
                holder.tvStatusBadge.setTextColor(Color.parseColor("#475569"))
                holder.tvStatusBadge.setBackgroundResource(R.drawable.bg_badge_purple)
            } else if (isCorrect) {
                holder.tvStatusBadge.text = "✅ ĐÚNG"
                holder.tvStatusBadge.setTextColor(Color.parseColor("#15803D"))
                holder.tvStatusBadge.setBackgroundResource(R.drawable.bg_badge_green)
            } else {
                holder.tvStatusBadge.text = "❌ SAI (Bạn chọn $userAns)"
                holder.tvStatusBadge.setTextColor(Color.parseColor("#B91C1C"))
                holder.tvStatusBadge.setBackgroundResource(R.drawable.bg_badge_purple)
            }

            resetOptionStyles(holder)

            highlightOption(holder, correctAns, isCorrectStyle = true)

            if (userAns.isNotEmpty() && !isCorrect) {
                highlightOption(holder, userAns, isCorrectStyle = false)
            }

            val userChoiceInfo = if (userAns.isNotEmpty()) " (Bạn chọn: $userAns)" else ""
            holder.tvExplanation.text = "💡 Đáp án đúng: $correctAns$userChoiceInfo\n📝 Giải thích: ${item.loiGiaiThich}"

            holder.btnAskAiItem.setOnClickListener {
                onHoiGiaSuClick(item)
            }
        }

        private fun resetOptionStyles(holder: VH) {
            val options = listOf(
                Pair(holder.layoutA, holder.circleA),
                Pair(holder.layoutB, holder.circleB),
                Pair(holder.layoutC, holder.circleC),
                Pair(holder.layoutD, holder.circleD)
            )
            for ((layout, circle) in options) {
                layout.setBackgroundResource(R.drawable.bg_option_normal)
                circle.setBackgroundResource(R.drawable.bg_circle_gray)
                circle.setTextColor(Color.parseColor("#64748B"))
            }
        }

        private fun highlightOption(holder: VH, option: String, isCorrectStyle: Boolean) {
            val bgRes = if (isCorrectStyle) R.drawable.bg_option_correct else R.drawable.bg_option_selected
            val circleBgRes = if (isCorrectStyle) R.drawable.bg_circle_green else R.drawable.bg_purple_circle

            when (option) {
                "A" -> {
                    holder.layoutA.setBackgroundResource(bgRes)
                    holder.circleA.setBackgroundResource(circleBgRes)
                    holder.circleA.setTextColor(Color.WHITE)
                }
                "B" -> {
                    holder.layoutB.setBackgroundResource(bgRes)
                    holder.circleB.setBackgroundResource(circleBgRes)
                    holder.circleB.setTextColor(Color.WHITE)
                }
                "C" -> {
                    holder.layoutC.setBackgroundResource(bgRes)
                    holder.circleC.setBackgroundResource(circleBgRes)
                    holder.circleC.setTextColor(Color.WHITE)
                }
                "D" -> {
                    holder.layoutD.setBackgroundResource(bgRes)
                    holder.circleD.setBackgroundResource(circleBgRes)
                    holder.circleD.setTextColor(Color.WHITE)
                }
            }
        }

        override fun getItemCount(): Int = list.size
    }
}
