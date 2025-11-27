package com.example.demo_avinash.presentation.UI.common
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.platform.LocalDensity
import java.text.SimpleDateFormat
import java.util.*

private fun Date.formatToCalendarDay(): String =
    SimpleDateFormat("d", Locale.getDefault()).format(this)

private fun Date.formatToMonthString(): String =
    SimpleDateFormat("MMMM yyyy", Locale.getDefault()).format(this)

@Composable
private fun CalendarCell(
    date: Date,
    signal: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val dayText = date.formatToCalendarDay()
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .fillMaxSize()
            .padding(2.dp)
            .background(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(8.dp)
            )
            .clickable(onClick = onClick)
    ) {
        if (signal) {
            Box(
                modifier = Modifier
                    .aspectRatio(1f)
                    .fillMaxSize()
                    .padding(8.dp)
                    .background(
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f),
                        shape = CircleShape
                    )
            )
        }
        Text(
            text = dayText,
            color = MaterialTheme.colorScheme.onSecondaryContainer,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Composable
private fun WeekdayCell(weekday: Int, modifier: Modifier = Modifier) {
    val cal = Calendar.getInstance().apply { set(Calendar.DAY_OF_WEEK, weekday) }
    val text = cal.getDisplayName(Calendar.DAY_OF_WEEK, Calendar.SHORT, Locale.getDefault()) ?: ""
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = text, color = MaterialTheme.colorScheme.onPrimaryContainer)
    }
}

@Composable
private fun CalendarGrid(
    dates: List<Pair<Date, Boolean>>,    // Pair(date, shouldShowSignal)
    onDateClick: (Date) -> Unit,
    startFromSunday: Boolean = true,
    modifier: Modifier = Modifier
) {
    val firstDate = dates.firstOrNull()?.first ?: return
    val cal = Calendar.getInstance().apply { time = firstDate }
    val firstWeekday = cal.get(Calendar.DAY_OF_WEEK)  // 1 = Sunday, … 7 = Saturday

    // Weekdays header
    val weekdays = (1..7).toList().let { list ->
        if (startFromSunday) list else list.drop(1) + list.take(1)
    }

    CalendarCustomLayout(modifier = modifier) {
        weekdays.forEach { wd ->
            WeekdayCell(weekday = wd)
        }

        val offset = if (startFromSunday) firstWeekday - 1 else (if (firstWeekday == 1) 6 else firstWeekday - 2)
        repeat(offset) {
            Spacer(modifier = Modifier)
        }

        dates.forEach { (date, signal) ->
            CalendarCell(
                date = date,
                signal = signal,
                onClick = { onDateClick(date) }
            )
        }
    }
}

@Composable
private fun CalendarCustomLayout(
    modifier: Modifier = Modifier,
    horizontalGapDp: Dp = 2.dp,
    verticalGapDp: Dp = 2.dp,
    content: @Composable () -> Unit,
) {
    val density = LocalDensity.current
    val horizontalGap = with(density) { horizontalGapDp.roundToPx() }
    val verticalGap = with(density) { verticalGapDp.roundToPx() }

    Layout(
        content = content,
        modifier = modifier
    ) { measurables, constraints ->

        val usableWidth = constraints.maxWidth
        val totalWidthWithoutGaps = (usableWidth - horizontalGap * 6).coerceAtLeast(1)
        val cellSize = (totalWidthWithoutGaps / 7).coerceAtLeast(1)

        var x = 0
        var y = 0

        val xPos = IntArray(measurables.size)
        val yPos = IntArray(measurables.size)

        measurables.forEachIndexed { i, _ ->
            if (x + cellSize > usableWidth) {
                x = 0
                y += cellSize + verticalGap
            }
            xPos[i] = x
            yPos[i] = y
            x += cellSize + horizontalGap
        }

        val placeables = measurables.map {
            it.measure(
                constraints.copy(
                    minWidth = cellSize,
                    maxWidth = cellSize,
                    minHeight = cellSize,
                    maxHeight = cellSize
                )
            )
        }

        layout(usableWidth, y + cellSize) {
            placeables.forEachIndexed { i, p ->
                p.placeRelative(xPos[i], yPos[i])
            }
        }
    }
}


@Composable
fun CalendarView(
    month: Date,
    dates: List<Pair<Date, Boolean>>,
    onDateClick: (Date) -> Unit,
    startFromSunday: Boolean = true,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        Text(
            text = month.formatToMonthString(),
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(8.dp)
        )

        CalendarGrid(
            dates = dates,
            onDateClick = onDateClick,
            startFromSunday = startFromSunday,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
