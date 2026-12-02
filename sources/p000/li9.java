package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public interface li9 {
    /* JADX INFO: renamed from: a */
    boolean mo1727a();

    /* JADX INFO: renamed from: d */
    long mo1728d(AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3);

    /* JADX INFO: renamed from: h */
    AbstractC0476mt mo1729h(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3);

    /* JADX INFO: renamed from: u */
    AbstractC0476mt mo1730u(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3);

    /* JADX INFO: renamed from: v */
    default AbstractC0476mt mo6825v(AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        return mo1729h(mo1728d(abstractC0476mt, abstractC0476mt2, abstractC0476mt3), abstractC0476mt, abstractC0476mt2, abstractC0476mt3);
    }
}
