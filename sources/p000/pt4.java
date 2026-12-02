package p000;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pt4 extends Writer {

    /* JADX INFO: renamed from: j */
    public final StringBuilder f27853j = new StringBuilder(128);

    /* JADX INFO: renamed from: i */
    public final String f27852i = "FragmentManager";

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m8497f();
    }

    /* JADX INFO: renamed from: f */
    public final void m8497f() {
        StringBuilder sb = this.f27853j;
        if (sb.length() > 0) {
            Log.d(this.f27852i, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        m8497f();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m8497f();
            } else {
                this.f27853j.append(c);
            }
        }
    }
}
