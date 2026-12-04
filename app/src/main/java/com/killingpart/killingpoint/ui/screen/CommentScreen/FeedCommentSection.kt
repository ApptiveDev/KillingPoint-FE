package com.killingpart.killingpoint.ui.screen.CommentScreen

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.killingpart.killingpoint.data.model.CommentPreview
import com.killingpart.killingpoint.data.repository.AuthRepository

/**
 * 피드/탐색 카드용 댓글 미리보기 바 + 댓글 시트.
 * 목록 응답의 commentPreview 로 시작하고, 시트를 닫으면 단건 조회로 미리보기를 다시 받아온다.
 */
@Composable
fun FeedCommentSection(
    diaryId: Long,
    initialPreview: CommentPreview?,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val repo = remember(context) { AuthRepository(context) }

    var preview by remember(diaryId, initialPreview) {
        mutableStateOf(initialPreview ?: CommentPreview())
    }
    var showSheet by remember(diaryId) { mutableStateOf(false) }
    var refreshVersion by remember(diaryId) { mutableIntStateOf(0) }

    LaunchedEffect(diaryId, refreshVersion) {
        if (refreshVersion == 0) return@LaunchedEffect
        repo.getDiaryDetail(diaryId).onSuccess { detail ->
            detail.commentPreview?.let { preview = it }
        }
    }

    CommentPreviewBar(
        preview = preview,
        onClick = { showSheet = true },
        modifier = modifier
    )

    if (showSheet) {
        CommentBottomSheet(
            diaryId = diaryId,
            onDismiss = { count ->
                showSheet = false
                preview = preview.copy(commentCount = count)
                // 미리보기 문구/아바타는 서버 기준으로 다시 받아온다
                refreshVersion++
            }
        )
    }
}
