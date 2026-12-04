package com.killingpart.killingpoint.data.model

import androidx.compose.foundation.pager.PageSize
import com.google.gson.annotations.SerializedName

data class FeedDiary(
    @SerializedName("diaryId")
    val diaryId: Long,
    val artist: String,
    @SerializedName("musicTitle")
    val musicTitle: String,
    @SerializedName("albumImageUrl")
    val albumImageUrl: String,
    val content: String,
    @SerializedName("videoUrl")
    val videoUrl: String,
    val scope: Scope,
    val duration: String,
    @SerializedName("totalDuration")
    val totalDuration: String?,
    val start: String,
    val end: String,
    @SerializedName("createDate")
    val createDate: String,
    @SerializedName("updateDate")
    val updateDate: String,
    val isLiked: Boolean,
    @SerializedName("isStored")
    val isStored: Boolean,
    val likeCount: Int,
    val userId: Long,
    val username: String,
    val tag: String,
    val profileImageUrl: String,
    // GET /api/diaries/random 추천 항목 (장르 추천 알고리즘). 일반 항목엔 없음
    @SerializedName("isRecommended")
    val isRecommended: Boolean = false,
    @SerializedName("recommendationReason")
    val recommendationReason: String? = null, // 예: "GENRE_MATCH"
    // 댓글 미리보기. 서버는 항상 내려주지만 구버전 응답 대비 nullable
    val commentPreview: CommentPreview? = null
) {
    val toDiary: Diary
        get() = Diary(
            id = diaryId,
            artist = artist,
            musicTitle = musicTitle,
            albumImageUrl = albumImageUrl,
            content = content,
            videoUrl = videoUrl,
            scope = scope,
            duration = duration,
            start = start,
            end = end,
            totalDuration = totalDuration?.toIntOrNull(),
            createDate = createDate,
            updateDate = updateDate,
            isLiked = isLiked,
            likeCount = likeCount
        )
}

data class FeedResponse(
    val content: List<FeedDiary>,
    val page: DiaryPage
)

data class RandomDiariesResponse(
    val content: List<FeedDiary>,
    val pageSize: Int
)