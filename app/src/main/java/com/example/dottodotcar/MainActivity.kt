package com.example.dottodotcar

import android.content.Context
import android.graphics.*
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.pow
import kotlin.math.sqrt

// Dot-to-dot patterns for different objects
val vehiclePatterns = listOf(
    // Car
    listOf(
        listOf(2 to 9, 3 to 9, 4 to 9, 5 to 9, 6 to 9, 7 to 9, 8 to 9, 9 to 9, 10 to 9, 11 to 9, 12 to 9), // bottom chassis
        listOf(2 to 9, 2 to 8, 2 to 7, 3 to 7), // front bumper
        listOf(3 to 7, 4 to 6, 5 to 6, 6 to 6, 7 to 6, 8 to 6, 9 to 6, 10 to 6, 11 to 6), // hood/front
        listOf(11 to 6, 12 to 7, 12 to 8, 12 to 9), // rear bumper
        listOf(4 to 6, 4 to 5, 5 to 5, 6 to 5, 7 to 5, 8 to 5, 9 to 5, 10 to 5, 11 to 5), // roof line
        listOf(11 to 5, 11 to 6), // rear window slope
        listOf(4 to 5, 4 to 6), // front window slope
        listOf(3 to 9, 3 to 10, 4 to 10, 5 to 10, 5 to 9, 4 to 9, 3 to 9), // left front wheel
        listOf(9 to 9, 9 to 10, 10 to 10, 11 to 10, 11 to 9, 10 to 9, 9 to 9), // right rear wheel
        listOf(3 to 7, 3 to 8, 4 to 8, 4 to 7), // left headlight
        listOf(10 to 7, 10 to 8, 11 to 8, 11 to 7) // right headlight
    ),

    // House
    listOf(
        // Main house structure - exact match to the image
        // Roof - triangular shape with peak at 8th dot from left, 3rd row from top
        listOf(8 to 3, 7 to 4, 6 to 5, 5 to 5, 4 to 5, 3 to 5), // left roof slope
        listOf(8 to 3, 9 to 4, 10 to 5, 11 to 5, 12 to 5, 13 to 5), // right roof slope
        listOf(3 to 5, 4 to 5, 5 to 5, 6 to 5, 7 to 5, 8 to 5, 9 to 5, 10 to 5, 11 to 5, 12 to 5, 13 to 5), // roof base

        // Main body - rectangular structure
        listOf(3 to 5, 3 to 6, 3 to 7, 3 to 8, 3 to 9), // left wall
        listOf(13 to 5, 13 to 6, 13 to 7, 13 to 8, 13 to 9), // right wall
        listOf(3 to 9, 4 to 9, 5 to 9, 6 to 9, 7 to 9, 8 to 9, 9 to 9, 10 to 9, 11 to 9, 12 to 9, 13 to 9), // bottom wall

        // Left window - square shape
        listOf(4 to 6, 5 to 6, 6 to 6), // left window top
        listOf(4 to 6, 4 to 7, 4 to 8), // left window left side
        listOf(6 to 6, 6 to 7, 6 to 8), // left window right side
        listOf(4 to 8, 5 to 8, 6 to 8), // left window bottom

        // Right window - square shape
        listOf(11 to 6, 12 to 6, 13 to 6), // right window top
        listOf(11 to 6, 11 to 7, 11 to 8), // right window left side
        listOf(13 to 6, 13 to 7, 13 to 8), // right window right side
        listOf(11 to 8, 12 to 8, 13 to 8), // right window bottom

        // Middle door/feature - rectangular shape
        listOf(8 to 7, 9 to 7, 10 to 7), // door top
        listOf(8 to 7, 8 to 8, 8 to 9), // door left side
        listOf(10 to 7, 10 to 8, 10 to 9), // door right side
        listOf(8 to 9, 9 to 9, 10 to 9), // door bottom

        // Additional details for clarity
        listOf(4 to 7, 5 to 7, 6 to 7), // left window middle
        listOf(11 to 7, 12 to 7, 13 to 7), // right window middle
        listOf(9 to 7, 9 to 8, 9 to 9), // door center
        listOf(4 to 7, 4 to 8), // left window vertical
        listOf(5 to 7, 5 to 8), // left window vertical
        listOf(6 to 7, 6 to 8), // left window vertical
        listOf(11 to 7, 11 to 8), // right window vertical
        listOf(12 to 7, 12 to 8), // right window vertical
        listOf(13 to 7, 13 to 8) // right window vertical
    ),

    // Bird (Sparrow) - Exact layout from image
    listOf(
        // Head - rounded square shape
        listOf(6 to 4, 7 to 4, 8 to 4, 9 to 4), // head top
        listOf(6 to 4, 6 to 5, 6 to 6), // head left side
        listOf(9 to 4, 9 to 5, 9 to 6), // head right side
        listOf(6 to 6, 7 to 6, 8 to 6, 9 to 6), // head bottom

        // Beak - small pointed beak
        listOf(9 to 5, 10 to 4), // beak upper
        listOf(9 to 5, 10 to 6), // beak lower

        // Eye - small horizontal line
        listOf(7 to 5, 8 to 5), // eye

        // Body - elongated oval shape
        listOf(5 to 7, 6 to 7, 7 to 7, 8 to 7, 9 to 7, 10 to 7), // body top
        listOf(5 to 7, 5 to 8, 5 to 9, 5 to 10), // body left side
        listOf(10 to 7, 10 to 8, 10 to 9, 10 to 10), // body right side
        listOf(5 to 10, 6 to 10, 7 to 10, 8 to 10, 9 to 10, 10 to 10), // body bottom

        // Wings - slightly spread
        listOf(6 to 8, 7 to 8, 8 to 8, 9 to 8), // wing top
        listOf(6 to 8, 5 to 9, 4 to 10), // left wing
        listOf(9 to 8, 10 to 9, 11 to 10), // right wing
        listOf(6 to 9, 7 to 9, 8 to 9, 9 to 9), // wing middle
        listOf(5 to 9, 6 to 9, 7 to 9, 8 to 9, 9 to 9, 10 to 9), // wing base

        // Tail - V-shaped
        listOf(7 to 10, 6 to 11, 5 to 12), // left tail
        listOf(8 to 10, 9 to 11, 10 to 12), // right tail
        listOf(6 to 11, 7 to 11, 8 to 11, 9 to 11), // tail base

        // Legs - thin legs
        listOf(6 to 10, 6 to 11, 6 to 12), // left leg
        listOf(9 to 10, 9 to 11, 9 to 12), // right leg

        // Internal connections - neck
        listOf(6 to 6, 6 to 7), // neck left
        listOf(7 to 6, 7 to 7), // neck center left
        listOf(8 to 6, 8 to 7), // neck center right
        listOf(9 to 6, 9 to 7), // neck right

        // Internal head details
        listOf(6 to 5, 7 to 5), // head detail
        listOf(7 to 5, 8 to 5), // head detail
        listOf(8 to 5, 9 to 5), // head detail

        // Internal body details
        listOf(7 to 8, 8 to 8), // body center
        listOf(7 to 9, 8 to 9) // body center
    ),

    // Star
    listOf(
        listOf(6 to 4, 7 to 5, 8 to 6, 9 to 7, 10 to 8), // top right point
        listOf(10 to 8, 9 to 9, 8 to 10, 7 to 11, 6 to 12), // bottom right point
        listOf(6 to 12, 5 to 11, 4 to 10, 3 to 9, 2 to 8), // bottom left point
        listOf(2 to 8, 3 to 7, 4 to 6, 5 to 5, 6 to 4), // top left point
        listOf(6 to 4, 6 to 5, 6 to 6, 6 to 7, 6 to 8, 6 to 9, 6 to 10, 6 to 11, 6 to 12), // center line
        listOf(2 to 8, 3 to 8, 4 to 8, 5 to 8, 6 to 8, 7 to 8, 8 to 8, 9 to 8, 10 to 8), // horizontal line
        listOf(4 to 6, 5 to 6, 6 to 6, 7 to 6, 8 to 6), // inner detail
        listOf(4 to 10, 5 to 10, 6 to 10, 7 to 10, 8 to 10) // inner detail
    ),

    // Chair - Exact layout from image
    listOf(
        // Backrest
        listOf(3 to 2, 3 to 3, 3 to 4, 3 to 5, 3 to 6, 3 to 7, 3 to 8, 3 to 9, 3 to 10), // left vertical edge
        listOf(4 to 3, 4 to 4, 4 to 5, 4 to 6, 4 to 7, 4 to 8, 4 to 9, 4 to 10, 4 to 11), // right vertical edge (front)
        listOf(3 to 2, 4 to 3), // top diagonal edge

        // Seat
        listOf(3 to 6, 4 to 6, 5 to 6, 6 to 6, 7 to 6), // front horizontal edge
        listOf(4 to 7, 5 to 7, 6 to 7, 7 to 7, 8 to 7), // back horizontal edge
        listOf(3 to 6, 4 to 7), // left diagonal edge
        listOf(7 to 6, 8 to 7), // right diagonal edge

        // Legs
        listOf(3 to 6, 3 to 7, 3 to 8, 3 to 9), // front-left leg
        listOf(7 to 6, 7 to 7, 7 to 8, 7 to 9), // front-right leg
        listOf(4 to 7, 4 to 8, 4 to 9, 4 to 10), // back-left leg
        listOf(8 to 7, 8 to 8, 8 to 9, 8 to 10), // back-right leg

        // Perspective/Connecting line
        listOf(4 to 3, 8 to 7) // long diagonal for depth
    ),

    // Bat - Exact layout from image
    listOf(
        // Starting point and three diverging paths
        listOf(3 to 8, 4 to 7, 5 to 7, 6 to 7, 7 to 7, 8 to 7, 9 to 7), // top path
        listOf(3 to 8, 4 to 8, 5 to 8, 6 to 8, 7 to 8, 8 to 8, 9 to 8, 10 to 8), // middle path
        listOf(3 to 8, 4 to 9, 5 to 9, 6 to 9, 7 to 9, 8 to 9, 9 to 9), // bottom path

        // Connecting segments
        listOf(9 to 7, 10 to 8), // top to middle connection
        listOf(9 to 9, 10 to 8), // bottom to middle connection

        // Stem/Handle
        listOf(10 to 8, 11 to 8, 12 to 8, 13 to 8, 14 to 8) // stem extending right
    ),

    // Water Bottle - Exact layout from image
    listOf(
        // Base - flat horizontal line
        listOf(5 to 10, 6 to 10, 7 to 10, 8 to 10, 9 to 10), // base

        // Main body - vertical sides
        listOf(5 to 10, 5 to 9, 5 to 8, 5 to 7, 5 to 6, 5 to 5), // left side
        listOf(9 to 10, 9 to 9, 9 to 8, 9 to 7, 9 to 6, 9 to 5), // right side

        // Shoulder/Taper - diagonal inward
        listOf(5 to 5, 6 to 4, 7 to 4, 8 to 4, 9 to 5), // shoulder taper

        // Neck - vertical narrow section
        listOf(6 to 4, 6 to 3, 6 to 2), // neck left side
        listOf(8 to 4, 8 to 3, 8 to 2), // neck right side

        // Cap - horizontal top
        listOf(6 to 2, 7 to 2, 8 to 2), // cap top
        listOf(6 to 1, 7 to 1, 8 to 1), // cap top edge
        listOf(6 to 1, 6 to 2), // cap left side
        listOf(8 to 1, 8 to 2) // cap right side
    ),

    // Apple - Rounded outline with stem and leaf
    listOf(
        // Apple body - outer rounded outline only
        listOf(6 to 6, 7 to 6, 8 to 6, 9 to 6), // top curve
        listOf(9 to 6, 10 to 7), // top-right curve
        listOf(10 to 7, 10 to 8, 10 to 9, 10 to 10), // right side
        listOf(10 to 10, 9 to 11), // bottom-right curve
        listOf(9 to 11, 8 to 11, 7 to 11, 6 to 11), // bottom curve
        listOf(6 to 11, 5 to 10), // bottom-left curve
        listOf(5 to 10, 5 to 9, 5 to 8, 5 to 7), // left side
        listOf(5 to 7, 6 to 6), // top-left curve (back to start)

        // Stem - connected to apple top curve
        listOf(7 to 6, 7 to 5), // stem base (connects to apple top)
        listOf(7 to 5, 7 to 4), // stem middle
        listOf(7 to 4, 7 to 3), // stem top

        // Leaf - attached to stem
        listOf(7 to 3, 8 to 3), // leaf base (connects to stem)
        listOf(8 to 3, 9 to 3), // leaf middle
        listOf(9 to 3, 9 to 4), // leaf tip
        listOf(8 to 3, 8 to 4, 9 to 4) // leaf outline
    ),

    // Bike
    listOf(
        listOf(4 to 9, 5 to 9, 6 to 9, 7 to 9, 8 to 9, 9 to 9, 10 to 9), // frame bottom
        listOf(7 to 9, 7 to 8, 7 to 7, 7 to 6, 7 to 5), // seat post
        listOf(7 to 5, 8 to 5, 9 to 5, 10 to 5), // seat
        listOf(7 to 7, 6 to 7, 5 to 7, 4 to 7), // handlebar
        listOf(4 to 7, 4 to 8, 4 to 9), // front fork
        listOf(10 to 9, 10 to 10, 11 to 10, 12 to 10, 12 to 9, 11 to 9, 10 to 9), // rear wheel
        listOf(4 to 9, 4 to 10, 5 to 10, 6 to 10, 6 to 9, 5 to 9, 4 to 9), // front wheel
        listOf(7 to 6, 8 to 6, 9 to 6), // top tube
        listOf(7 to 8, 8 to 8, 9 to 8, 10 to 8) // down tube
    ),

    // Bus
    listOf(
        listOf(2 to 9, 3 to 9, 4 to 9, 5 to 9, 6 to 9, 7 to 9, 8 to 9, 9 to 9, 10 to 9, 11 to 9, 12 to 9, 13 to 9), // bottom
        listOf(2 to 9, 2 to 8, 2 to 7, 3 to 7), // front
        listOf(3 to 7, 4 to 6, 5 to 6, 6 to 6, 7 to 6, 8 to 6, 9 to 6, 10 to 6, 11 to 6, 12 to 6), // hood
        listOf(12 to 6, 13 to 7, 13 to 8, 13 to 9), // rear
        listOf(4 to 6, 4 to 5, 5 to 5, 6 to 5, 7 to 5, 8 to 5, 9 to 5, 10 to 5, 11 to 5, 12 to 5), // roof
        listOf(12 to 5, 12 to 6), // rear window
        listOf(4 to 5, 4 to 6), // front window
        listOf(3 to 9, 3 to 10, 4 to 10, 5 to 10, 5 to 9, 4 to 9, 3 to 9), // front wheel
        listOf(11 to 9, 11 to 10, 12 to 10, 13 to 10, 13 to 9, 12 to 9, 11 to 9), // rear wheel
        listOf(5 to 6, 6 to 6, 7 to 6, 8 to 6, 9 to 6, 10 to 6, 11 to 6), // windshield
        listOf(5 to 5, 6 to 5, 7 to 5, 8 to 5, 9 to 5, 10 to 5, 11 to 5), // roof
        listOf(6 to 5, 6 to 6), // door
        listOf(8 to 5, 8 to 6), // door
        listOf(10 to 5, 10 to 6), // door
        listOf(5 to 6, 5 to 5), // window
        listOf(7 to 6, 7 to 5), // window
        listOf(9 to 6, 9 to 5), // window
        listOf(11 to 6, 11 to 5) // window
    )
)

class MainActivity : AppCompatActivity() {
    private lateinit var exampleCarView: ExampleCarView
    private lateinit var drawingGameView: DrawingGameView
    private lateinit var clearButton: Button
    private lateinit var checkButton: Button
    private lateinit var drawButton: Button
    private lateinit var eraserButton: Button
    private lateinit var scoreText: TextView
    private lateinit var newGameButton: Button

    private var startTime: Long = 0
    private var isDrawingStarted = false
    private var currentVehicleIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initialize views
        exampleCarView = findViewById(R.id.exampleCarView)
        drawingGameView = findViewById(R.id.drawingGameView)
        clearButton = findViewById(R.id.clearButton)
        checkButton = findViewById(R.id.checkButton)
        drawButton = findViewById(R.id.drawButton)
        eraserButton = findViewById(R.id.eraserButton)
        scoreText = findViewById(R.id.scoreText)
        newGameButton = findViewById(R.id.newGameButton)

        // Set up button listeners
        clearButton.setOnClickListener {
            drawingGameView.clearDrawing()
            updateScore(0)
            isDrawingStarted = false
        }

        checkButton.setOnClickListener {
            val score = drawingGameView.checkDrawing()
            updateScore(score)

            // Show score in toast for debugging
            android.widget.Toast.makeText(this, "Score: $score% - Drawing Started: $isDrawingStarted", android.widget.Toast.LENGTH_LONG).show()

            // Check if drawing is completed (score >= 30%)
            if (score >= 30 && isDrawingStarted) {
                showCongratulationsDialog(score)
            }

            // Test dialog - show congratulations even with low score for testing
            if (score >= 10) {
                showCongratulationsDialog(score)
            }
        }

        drawButton.setOnClickListener {
            drawingGameView.selectTool("draw")
            updateButtonStates("draw")
        }

        eraserButton.setOnClickListener {
            drawingGameView.selectTool("eraser")
            updateButtonStates("eraser")
        }

        newGameButton.setOnClickListener {
            startNewGame()
        }

        // Set initial tool
        updateButtonStates("draw")

        // Set up drawing listener to track when drawing starts
        drawingGameView.setOnDrawingStartedListener {
            if (!isDrawingStarted) {
                startTime = System.currentTimeMillis()
                isDrawingStarted = true
            }
        }
    }

    private fun updateScore(score: Int) {
        scoreText.text = "Score: $score"
    }

    private fun updateButtonStates(activeTool: String) {
        drawButton.isSelected = activeTool == "draw"
        eraserButton.isSelected = activeTool == "eraser"
    }

    private fun startNewGame() {
        currentVehicleIndex = (currentVehicleIndex + 1) % vehiclePatterns.size
        exampleCarView.setVehiclePattern(currentVehicleIndex)
        drawingGameView.setVehiclePattern(currentVehicleIndex)
        drawingGameView.clearDrawing()
        updateScore(0)
        isDrawingStarted = false
        startTime = 0

        // Update the title to show current object
        val objectNames = listOf("Car", "House", "Bird", "Star", "Chair", "Bat", "Bottle", "Apple", "Bike", "Bus")
        val currentObjectName = objectNames[currentVehicleIndex]
        findViewById<TextView>(R.id.titleText).text = "Dot-to-Dot $currentObjectName Game"
    }

    private fun showCongratulationsDialog(score: Int) {
        val endTime = System.currentTimeMillis()
        val timeElapsed = (endTime - startTime) / 1000 // Convert to seconds

        val minutes = timeElapsed / 60
        val seconds = timeElapsed % 60

        val timeText = if (minutes > 0) {
            "$minutes min $seconds sec"
        } else {
            "$seconds seconds"
        }

        val objectNames = listOf("Car", "House", "Bird", "Star", "Chair", "Bat", "Bottle", "Apple", "Bike", "Bus")
        val currentObjectName = objectNames[currentVehicleIndex]

        val message = "🎉 Congratulations! 🎉\n\n" +
                "Your $currentObjectName drawing is successfully completed!\n\n" +
                "Your drawing matches the example $currentObjectName very well!\n\n" +
                "Score: $score%\n" +
                "Time: $timeText\n\n" +
                "Excellent work! You've successfully completed the dot-to-dot $currentObjectName drawing!\n\n" +
                "🎊 Well done! 🎊"

        android.app.AlertDialog.Builder(this)
            .setTitle("🎊 Congratulations! $currentObjectName Drawing Complete! 🎊")
            .setMessage(message)
            .setPositiveButton("Play Again") { _, _ ->
                startNewGame()
            }
            .setNegativeButton("Close") { _, _ ->
                // Just close the dialog
            }
            .setCancelable(false)
            .show()
    }
}

// Example Car View - Shows the already drawn car in top half
class ExampleCarView @JvmOverloads constructor(
    context: Context,
    attrs: android.util.AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val examplePaint = Paint()
    private val dotPaint = Paint()

    private val dotSize = 8f
    private val dotSpacing = 50f
    private val gridCols = 15
    private val gridRows = 15

    private val exampleDots = mutableListOf<Dot>()
    private var currentVehicleIndex = 0

    data class Dot(val x: Float, val y: Float, val row: Int, val col: Int)

    init {
        setupPaints()
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        createDots()
    }

    private fun setupPaints() {
        // Example car paint - using a vibrant color
        examplePaint.apply {
            color = Color.parseColor("#FF6B35") // Vibrant orange color
            strokeWidth = 6f
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
            isAntiAlias = true
        }

        // Dot paint
        dotPaint.apply {
            color = Color.BLACK
            style = Paint.Style.FILL
            isAntiAlias = true
        }
    }

    private fun createDots() {
        exampleDots.clear()
        val centerX = width / 2f
        val centerY = height / 2f - 20f // Move up slightly to make room for bottom wheels
        val totalWidth = (gridCols - 1) * dotSpacing
        val totalHeight = (gridRows - 1) * dotSpacing
        val startX = centerX - totalWidth / 2f
        val startY = centerY - totalHeight / 2f

        for (row in 0 until gridRows) {
            for (col in 0 until gridCols) {
                val x = startX + col * dotSpacing
                val y = startY + row * dotSpacing
                exampleDots.add(Dot(x, y, row, col))
            }
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // Clear canvas
        canvas.drawColor(Color.WHITE)

        // Draw example car
        drawExampleCar(canvas)

        // Draw dots
        drawDots(canvas)
    }

    private fun drawExampleCar(canvas: Canvas) {
        val currentPattern = vehiclePatterns[currentVehicleIndex]
        currentPattern.forEach { path ->
            if (path.size >= 2) {
                val pathDots = path.mapNotNull { (col, row) ->
                    exampleDots.find { it.col == col && it.row == row }
                }

                if (pathDots.size >= 2) {
                    val path = Path()
                    path.moveTo(pathDots[0].x, pathDots[0].y)

                    for (i in 1 until pathDots.size) {
                        path.lineTo(pathDots[i].x, pathDots[i].y)
                    }

                    canvas.drawPath(path, examplePaint)
                }
            }
        }
    }

    private fun drawDots(canvas: Canvas) {
        exampleDots.forEach { dot ->
            canvas.drawCircle(dot.x, dot.y, dotSize + 1, Paint().apply {
                color = Color.WHITE
                style = Paint.Style.FILL
            })
            canvas.drawCircle(dot.x, dot.y, dotSize, dotPaint)
        }
    }

    fun setVehiclePattern(index: Int) {
        currentVehicleIndex = index
        invalidate()
    }
}

// Drawing Game View - Interactive drawing area in bottom half
class DrawingGameView @JvmOverloads constructor(
    context: Context,
    attrs: android.util.AttributeSet? = null,
    defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val dotPaint = Paint()
    private val linePaint = Paint()

    private val dotSize = 8f
    private val dotSpacing = 50f
    private val gridCols = 15
    private val gridRows = 15

    private val drawingDots = mutableListOf<Dot>()
    private val lines = mutableListOf<Line>()
    private var selectedDot: Dot? = null
    private var isDrawing = false
    private var currentTool = "draw"
    private var onDrawingStartedListener: (() -> Unit)? = null
    private var currentVehicleIndex = 0

    private val carPath = listOf(
        // Main car body - realistic modern car
        listOf(1 to 7, 2 to 7, 3 to 7, 4 to 7, 5 to 7, 6 to 7, 7 to 7, 8 to 7, 9 to 7, 10 to 7, 11 to 7), // bottom chassis
        listOf(1 to 7, 1 to 6, 1 to 5, 2 to 5), // front bumper
        listOf(2 to 5, 3 to 4, 4 to 4, 5 to 4, 6 to 4, 7 to 4, 8 to 4, 9 to 4, 10 to 4), // hood/front
        listOf(10 to 4, 11 to 5, 11 to 6, 11 to 7), // rear bumper

        // Car cabin - modern design
        listOf(3 to 4, 3 to 3, 4 to 3, 5 to 3, 6 to 3, 7 to 3, 8 to 3, 9 to 3, 10 to 3), // roof line
        listOf(10 to 3, 10 to 4), // rear window slope
        listOf(3 to 3, 3 to 4), // front window slope

        // Windows and details
        listOf(4 to 4, 5 to 4, 6 to 4, 7 to 4, 8 to 4, 9 to 4), // front windshield
        listOf(4 to 3, 5 to 3, 6 to 3, 7 to 3, 8 to 3, 9 to 3), // roof
        listOf(9 to 3, 9 to 4), // rear windshield

        // Modern wheels with better positioning
        listOf(2 to 7, 2 to 8, 3 to 8, 4 to 8, 4 to 7, 3 to 7, 2 to 7), // left front wheel
        listOf(2 to 7, 2 to 8, 4 to 8, 4 to 7), // left wheel bottom

        listOf(8 to 7, 8 to 8, 9 to 8, 10 to 8, 10 to 7, 9 to 7, 8 to 7), // right rear wheel
        listOf(8 to 7, 8 to 8, 10 to 8, 10 to 7), // right wheel bottom

        // Car features - modern details
        listOf(2 to 5, 2 to 6, 3 to 6, 3 to 5), // left headlight
        listOf(9 to 5, 9 to 6, 10 to 6, 10 to 5), // right headlight
        listOf(5 to 7, 6 to 7, 7 to 7), // front grille
        listOf(1 to 6, 2 to 6), // front detail
        listOf(10 to 6, 11 to 6), // rear detail

        // Additional modern car details
        listOf(4 to 4, 5 to 4, 6 to 4, 7 to 4, 8 to 4), // hood line
        listOf(3 to 5, 4 to 5, 5 to 5, 6 to 5, 7 to 5, 8 to 5, 9 to 5), // side panels
        listOf(2 to 6, 3 to 6, 4 to 6, 5 to 6, 6 to 6, 7 to 6, 8 to 6, 9 to 6, 10 to 6) // bottom trim
    )

    data class Dot(val x: Float, val y: Float, val row: Int, val col: Int, var connected: Boolean = false)
    data class Line(val from: Dot, val to: Dot)

    init {
        setupPaints()
    }

    override fun onSizeChanged(w: Int, h: Int, oldw: Int, oldh: Int) {
        super.onSizeChanged(w, h, oldw, oldh)
        createDots()
    }

    private fun setupPaints() {
        // Dot paint
        dotPaint.apply {
            color = Color.BLACK
            style = Paint.Style.FILL
            isAntiAlias = true
        }

        // Line paint for user drawing
        linePaint.apply {
            color = Color.BLACK
            strokeWidth = 6f
            style = Paint.Style.STROKE
            strokeCap = Paint.Cap.ROUND
            strokeJoin = Paint.Join.ROUND
            isAntiAlias = true
        }
    }

    private fun createDots() {
        drawingDots.clear()
        val centerX = width / 2f
        val centerY = height / 2f - 20f // Move up slightly to match top half
        val totalWidth = (gridCols - 1) * dotSpacing
        val totalHeight = (gridRows - 1) * dotSpacing
        val startX = centerX - totalWidth / 2f
        val startY = centerY - totalHeight / 2f

        for (row in 0 until gridRows) {
            for (col in 0 until gridCols) {
                val x = startX + col * dotSpacing
                val y = startY + row * dotSpacing
                drawingDots.add(Dot(x, y, row, col))
            }
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        // Clear canvas
        canvas.drawColor(Color.WHITE)

        // Draw dots
        drawDots(canvas)

        // Draw user lines
        drawUserLines(canvas)
    }

    private fun drawDots(canvas: Canvas) {
        drawingDots.forEach { dot ->
            canvas.drawCircle(dot.x, dot.y, dotSize + 2, Paint().apply {
                color = Color.WHITE
                style = Paint.Style.FILL
            })
            canvas.drawCircle(dot.x, dot.y, dotSize, dotPaint)
        }
    }

    private fun drawUserLines(canvas: Canvas) {
        lines.forEach { line ->
            canvas.drawLine(line.from.x, line.from.y, line.to.x, line.to.y, linePaint)
        }
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        val x = event.x
        val y = event.y

        when (event.action) {
            MotionEvent.ACTION_DOWN -> {
                if (currentTool == "eraser") {
                    eraseLinesAtPosition(x, y)
                } else {
                    val dot = getDotAtPosition(x, y)
                    if (dot != null) {
                        selectedDot = dot
                        isDrawing = true
                    }
                }
                return true
            }
            MotionEvent.ACTION_MOVE -> {
                if (isDrawing && selectedDot != null) {
                    val dot = getDotAtPosition(x, y)
                    if (dot != null && dot != selectedDot) {
                        if (currentTool == "draw") {
                            drawLine(selectedDot!!, dot)
                        } else if (currentTool == "eraser") {
                            eraseLine(selectedDot!!, dot)
                        }
                        selectedDot = dot
                    }
                }
                return true
            }
            MotionEvent.ACTION_UP -> {
                isDrawing = false
                selectedDot = null
                return true
            }
        }
        return super.onTouchEvent(event)
    }

    private fun getDotAtPosition(x: Float, y: Float): Dot? {
        return drawingDots.find { dot ->
            val distance = sqrt((dot.x - x).pow(2) + (dot.y - y).pow(2))
            distance <= dotSize + 10
        }
    }

    private fun drawLine(fromDot: Dot, toDot: Dot) {
        // Check if line already exists
        val lineExists = lines.any { line ->
            (line.from == fromDot && line.to == toDot) ||
                    (line.from == toDot && line.to == fromDot)
        }

        if (!lineExists) {
            lines.add(Line(fromDot, toDot))
            fromDot.connected = true
            toDot.connected = true
            invalidate()

            // Notify that drawing has started
            onDrawingStartedListener?.invoke()
        }
    }

    private fun eraseLine(fromDot: Dot, toDot: Dot) {
        val lineIndex = lines.indexOfFirst { line ->
            (line.from == fromDot && line.to == toDot) ||
                    (line.from == toDot && line.to == fromDot)
        }

        if (lineIndex != -1) {
            lines.removeAt(lineIndex)
            invalidate()
        }
    }

    private fun eraseLinesAtPosition(x: Float, y: Float) {
        for (i in lines.size - 1 downTo 0) {
            val line = lines[i]
            val distance = distanceToLine(x, y, line.from.x, line.from.y, line.to.x, line.to.y)

            if (distance < 15) {
                lines.removeAt(i)
                invalidate()
                break
            }
        }
    }

    private fun distanceToLine(px: Float, py: Float, x1: Float, y1: Float, x2: Float, y2: Float): Float {
        val A = px - x1
        val B = py - y1
        val C = x2 - x1
        val D = y2 - y1

        val dot = A * C + B * D
        val lenSq = C * C + D * D
        val param = if (lenSq != 0f) dot / lenSq else -1f

        val xx: Float
        val yy: Float

        when {
            param < 0 -> {
                xx = x1
                yy = y1
            }
            param > 1 -> {
                xx = x2
                yy = y2
            }
            else -> {
                xx = x1 + param * C
                yy = y1 + param * D
            }
        }

        val dx = px - xx
        val dy = py - yy
        return sqrt(dx * dx + dy * dy)
    }

    fun clearDrawing() {
        lines.clear()
        drawingDots.forEach { it.connected = false }
        invalidate()
    }

    fun selectTool(tool: String) {
        currentTool = tool
    }

    fun setOnDrawingStartedListener(listener: () -> Unit) {
        onDrawingStartedListener = listener
    }

    fun setVehiclePattern(index: Int) {
        currentVehicleIndex = index
        invalidate()
    }

    fun checkDrawing(): Int {
        var correctLines = 0
        var totalLines = 0

        // Check each line in the current vehicle pattern against drawing dots
        val currentPattern = vehiclePatterns[currentVehicleIndex]
        currentPattern.forEach { path ->
            for (i in 0 until path.size - 1) {
                val start = path[i]
                val end = path[i + 1]

                val startDot = drawingDots.find { it.col == start.first && it.row == start.second }
                val endDot = drawingDots.find { it.col == end.first && it.row == end.second }

                if (startDot != null && endDot != null) {
                    totalLines++

                    val lineExists = lines.any { line ->
                        (line.from == startDot && line.to == endDot) ||
                                (line.from == endDot && line.to == startDot)
                    }

                    if (lineExists) {
                        correctLines++
                    }
                }
            }
        }

        return if (totalLines > 0) {
            ((correctLines.toFloat() / totalLines.toFloat()) * 100).toInt()
        } else {
            0
        }
    }
}