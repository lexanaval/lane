package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r33 implements lo8 {

    /* JADX INFO: renamed from: i */
    public final Context f29878i;

    /* JADX INFO: renamed from: j */
    public final String f29879j;

    /* JADX INFO: renamed from: k */
    public final tf1 f29880k;

    /* JADX INFO: renamed from: l */
    public final rp8 f29881l;

    /* JADX INFO: renamed from: m */
    public boolean f29882m;

    public r33(Context context, String str, tf1 tf1Var) {
        tf1Var.getClass();
        this.f29878i = context;
        this.f29879j = str;
        this.f29880k = tf1Var;
        this.f29881l = new rp8(new xh2(this, (byte) 4));
    }

    @Override // p000.lo8
    /* JADX INFO: renamed from: E */
    public final m33 mo6924E() {
        return ((q33) this.f29881l.getValue()).m8636f(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        rp8 rp8Var = this.f29881l;
        if (rp8Var.mo3196a()) {
            ((q33) rp8Var.getValue()).close();
        }
    }

    @Override // p000.lo8
    public final String getDatabaseName() {
        return this.f29879j;
    }

    @Override // p000.lo8
    public final void setWriteAheadLoggingEnabled(boolean z) {
        rp8 rp8Var = this.f29881l;
        if (rp8Var.mo3196a()) {
            ((q33) rp8Var.getValue()).setWriteAheadLoggingEnabled(z);
        }
        this.f29882m = z;
    }
}
