package com.example.othelloboardview

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.util.AttributeSet
import android.view.View
import kotlin.math.min

// ... 상단 import 부분은 동일 ...

class OthelloBoardView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    // 붓 설정 (Padding이 적용된 영역에 그릴 예정)
    private val boardPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.parseColor("#2E7D32") }
    private val linePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.BLACK
        strokeWidth = 4f
        style = Paint.Style.STROKE
    }
    private val blackPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.BLACK }
    private val whitePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply { color = Color.WHITE }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // [핵심] 4방향 Padding 값을 가져와서 그릴 영역을 계산합니다.
        val usableWidth = width - paddingLeft - paddingRight
        val usableHeight = height - paddingTop - paddingBottom
        val boardSize = min(usableWidth, usableHeight).toFloat()

        // 보드를 정중앙에 배치하기 위한 시작 좌표(startX, startY) 계산
        val startX = paddingLeft + (usableWidth - boardSize) / 2f
        val startY = paddingTop + (usableHeight - boardSize) / 2f
        val cellSize = boardSize / 8f

        // 1. 배경 그리기 (계산된 시작점 기준)
        canvas.drawRect(startX, startY, startX + boardSize, startY + boardSize, boardPaint)

        // 2. 격자 그리기 (0..8)
        for (i in 0..8) {
            val pos = i * cellSize
            // 가로선
            canvas.drawLine(startX, startY + pos, startX + boardSize, startY + pos, linePaint)
            // 세로선
            canvas.drawLine(startX + pos, startY, startX + pos, startY + boardSize, linePaint)
        }

        // 3. 돌 그리기 (startX, startY를 더해줘야 패딩 안쪽 중앙에 그려짐)
        val r = cellSize * 0.4f
        val midX = startX + boardSize / 2f
        val midY = startY + boardSize / 2f

        canvas.drawCircle(midX - cellSize/2, midY - cellSize/2, r, whitePaint)
        canvas.drawCircle(midX + cellSize/2, midY + cellSize/2, r, whitePaint)
        canvas.drawCircle(midX + cellSize/2, midY - cellSize/2, r, blackPaint)
        canvas.drawCircle(midX - cellSize/2, midY + cellSize/2, r, blackPaint)
    }
}