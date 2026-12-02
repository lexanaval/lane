package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public enum qg2 {
    HOME_CHECK(600, 1, false),
    SEASON_CLOSED(601, 11, false),
    RESTORE_STARTED(602, 20, false),
    OFFLINE(603, 11, false),
    COOLDOWN(604, 10, false),
    RETRY_SCHEDULED(605, 10, false),
    ENVIRONMENT_CHANGED(606, 13, false),
    NO_PLAYABLE_CUES(607, 11, false),
    BANNER_READY(608, 6, true),
    SUMMARY_READY(609, 6, true),
    LOAD_FAILED(610, 11, false),
    REPORT_ABSENT(611, 11, false),
    PREPARING_MEDIA(612, 15, false),
    OWNER_CHANGED(613, 13, false),
    BANNER_LISTED(614, 6, true),
    SUMMARY_LISTED(615, 6, true),
    ENTRY_SESSION_MISMATCH(616, 13, false),
    REPORT_REQUEST(620, 18, false),
    REPORT_READY(621, 19, true),
    REPORT_UNAVAILABLE(622, 19, false),
    REPORT_NO_HISTORY(623, 19, false),
    REPORT_TOO_MUCH_HISTORY(624, 19, false),
    REPORT_UNKNOWN_STATUS(625, 19, false),
    REPORT_MISSING(626, 19, false),
    REPORT_INVALID_SNAPSHOT(627, 19, false),
    REPORT_INVALID_PERIOD(628, 19, false),
    REPORT_INVALID_MONTHS(629, 19, false),
    REPORT_INVALID_RANKS(630, 19, false),
    REPORT_INVALID_COUNTS(631, 19, false),
    REPORT_DECODE_FAILED(632, 19, false),
    REPORT_REQUEST_FAILED(633, 19, false),
    REPORT_RATE_LIMITED_LOCAL(634, 10, false),
    REPORT_SESSION_CHANGED(635, 13, false),
    REPORT_SEASON_CLOSED(636, 11, false),
    MEMORY_HIT(650, 14, true),
    DISK_HIT(651, 14, true),
    DISK_MISS(652, 20, false),
    MANIFEST_STARTED(653, 21, false),
    MANIFEST_READY(654, 21, true),
    PLAN_EMPTY(655, 11, false),
    ARTWORK_STARTED(656, 15, false),
    ARTWORK_READY(657, 16, true),
    AUDIO_STARTED(658, 15, false),
    AUDIO_READY(659, 16, true),
    AUDIO_RESOLVE_FAILED(660, 4, false),
    AUDIO_CACHE_FAILED(661, 17, false),
    PRUNE(662, 20, true),
    EDITION_WRITE(663, 16, true),
    EDITION_NOT_SAVED(664, 16, false),
    PLAN_EXHAUSTED(665, 11, false),
    PRUNE_STARTED(666, 20, false),
    EDITION_WRITE_STARTED(667, 15, false),
    BOOKMARK_READ(668, 20, false);


    /* JADX INFO: renamed from: i */
    public final short f28783i;

    /* JADX INFO: renamed from: j */
    public final byte f28784j;

    /* JADX INFO: renamed from: k */
    public final boolean f28785k;

    /* JADX WARN: Multi-variable type inference failed */
    qg2(int i, int i2, boolean z) {
        this.f28783i = i;
        this.f28784j = i2;
        this.f28785k = z;
    }
}
