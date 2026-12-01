package com.example.quizaiapp.data.presentation.quizz

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.ScrollView
import android.widget.TextView
import androidx.lifecycle.lifecycleScope
import com.example.quizaiapp.BuildConfig
import com.example.quizaiapp.R
import com.example.quizaiapp.data.local.KetNoiCoSoDuLieu
import com.example.quizaiapp.data.local.entity.ChiTietCauHoiAi
import com.example.quizaiapp.data.repository.GeminiRepository
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import kotlinx.coroutines.launch

class GiaSuAiBottomSheetFragment : BottomSheetDialogFragment() {

    private lateinit var cauHoi: ChiTietCauHoiAi

    companion object {
        fun newInstance(
            noiDung: String,
            paA: String,
            paB: String,
            paC: String,
            paD: String,
            dapAn: String,
            giaiThich: String
        ): GiaSuAiBottomSheetFragment {
            val fragment = GiaSuAiBottomSheetFragment()
            fragment.cauHoi = ChiTietCauHoiAi(
                idDeThi = "",
                noiDungCauHoi = noiDung,
                phuongAnA = paA,
                phuongAnB = paB,
                phuongAnC = paC,
                phuongAnD = paD,
                dapAnChinhXac = dapAn,
                loiGiaiThich = giaiThich
            )
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.dialog_gia_su_ai, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnCloseGiaSu = view.findViewById<ImageView>(R.id.btnCloseGiaSu)
        val tvQuestionContentPreview = view.findViewById<TextView>(R.id.tvQuestionContentPreview)
        val tvCorrectAnswerPreview = view.findViewById<TextView>(R.id.tvCorrectAnswerPreview)
        val layoutChatMessages = view.findViewById<LinearLayout>(R.id.layoutChatMessages)
        val scrollChatContainer = view.findViewById<ScrollView>(R.id.scrollChatContainer)
        val pbLoadingAi = view.findViewById<ProgressBar>(R.id.pbLoadingAi)

        val btnChipExplain = view.findViewById<Button>(R.id.btnChipExplain)
        val btnChipWhyCorrect = view.findViewById<Button>(R.id.btnChipWhyCorrect)
        val btnChipExample = view.findViewById<Button>(R.id.btnChipExample)
        val btnChipMemoryHint = view.findViewById<Button>(R.id.btnChipMemoryHint)

        val edtUserQuestion = view.findViewById<EditText>(R.id.edtUserQuestion)
        val btnSendQuestion = view.findViewById<Button>(R.id.btnSendQuestion)

        tvQuestionContentPreview.text = cauHoi.noiDungCauHoi
        val dapAnText = when (cauHoi.dapAnChinhXac.uppercase()) {
            "A" -> cauHoi.phuongAnA
            "B" -> cauHoi.phuongAnB
            "C" -> cauHoi.phuongAnC
            "D" -> cauHoi.phuongAnD
            else -> cauHoi.phuongAnA
        }
        tvCorrectAnswerPreview.text = "Đáp án đúng: Phương án ${cauHoi.dapAnChinhXac} ($dapAnText)"

        btnCloseGiaSu.setOnClickListener { dismiss() }

        val db = KetNoiCoSoDuLieu.layInstance(requireContext().applicationContext)
        val geminiRepo = GeminiRepository(db.truyVanDeThiDao(), BuildConfig.GEMINI_API_KEY)

        addChatMessage(
            layoutChatMessages,
            scrollChatContainer,
            "🤖 Gia Sư AI",
            "Chào bạn! Mình là Gia sư AI. Bạn đang thắc mắc gì về câu hỏi này? Hãy chọn các gợi ý bên dưới hoặc tự nhập thắc mắc nhé! 👋",
            isUser = false
        )

        val guiCauHoiAi = { message: String ->
            if (message.isNotBlank()) {
                addChatMessage(layoutChatMessages, scrollChatContainer, "👤 Bạn", message, isUser = true)
                edtUserQuestion.setText("")
                pbLoadingAi.visibility = View.VISIBLE

                viewLifecycleOwner.lifecycleScope.launch {
                    val result = geminiRepo.hoiGiaSuAi(cauHoi, message)
                    pbLoadingAi.visibility = View.GONE
                    val aiReply = if (result.isSuccess) {
                        result.getOrNull() ?: "🤖 Gia sư AI hiện chưa thể trả lời."
                    } else {
                        result.exceptionOrNull()?.message ?: "⚠️ Không thể kết nối dịch vụ AI. Vui lòng kiểm tra kết nối Internet của bạn!"
                    }
                    addChatMessage(layoutChatMessages, scrollChatContainer, "🤖 Gia Sư AI", aiReply, isUser = false)
                }
            }
        }

        btnSendQuestion.setOnClickListener {
            val userMsg = edtUserQuestion.text.toString().trim()
            guiCauHoiAi(userMsg)
        }

        btnChipExplain.setOnClickListener { guiCauHoiAi("Hãy giải thích câu hỏi này theo cách đơn giản, dễ hiểu nhất giúp tôi.") }
        btnChipWhyCorrect.setOnClickListener { guiCauHoiAi("Tại sao đáp án ${cauHoi.dapAnChinhXac} lại đúng?") }
        btnChipExample.setOnClickListener { guiCauHoiAi("Cho tôi xin ví dụ thực tế liên quan đến kiến thức của câu hỏi này.") }
        btnChipMemoryHint.setOnClickListener { guiCauHoiAi("Cho tôi xin mẹo ghi nhớ nhanh dạng bài tập này.") }
    }

    private fun addChatMessage(
        container: LinearLayout,
        scroll: ScrollView,
        sender: String,
        text: String,
        isUser: Boolean
    ) {
        val itemLayout = LinearLayout(requireContext()).apply {
            orientation = LinearLayout.VERTICAL
            val lp = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                topMargin = 10
                bottomMargin = 6
            }
            layoutParams = lp
            gravity = if (isUser) android.view.Gravity.END else android.view.Gravity.START
        }

        val tv = TextView(requireContext()).apply {
            setText("$sender:\n$text")
            textSize = 13f
            setPadding(32, 20, 32, 20)
            setTextColor(if (isUser) Color.WHITE else Color.parseColor("#344200"))
            setBackgroundResource(if (isUser) R.drawable.bg_user_chat_bubble else R.drawable.bg_ai_chat_bubble)

            val tvLp = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                gravity = if (isUser) android.view.Gravity.END else android.view.Gravity.START
            }
            layoutParams = tvLp
            maxWidth = (resources.displayMetrics.widthPixels * 0.82).toInt()
        }

        itemLayout.addView(tv)
        container.addView(itemLayout)
        scroll.post { scroll.fullScroll(ScrollView.FOCUS_DOWN) }
    }
}
