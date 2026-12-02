package p000;

import java.io.File;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pu2 extends AbstractC0818w0 {

    /* JADX INFO: renamed from: k */
    public final ArrayDeque f27885k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ c42 f27886l;

    public pu2(c42 c42Var) {
        this.f27886l = c42Var;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f27885k = arrayDeque;
        File file = (File) c42Var.f3684b;
        if (file.isDirectory()) {
            arrayDeque.push(m8500c(file));
        } else if (file.isFile()) {
            arrayDeque.push(new nu2(file));
        } else {
            this.f37883i = (byte) 2;
        }
    }

    @Override // p000.AbstractC0818w0
    /* JADX INFO: renamed from: a */
    public final void mo2869a() {
        File file;
        while (true) {
            ArrayDeque arrayDeque = this.f27885k;
            qu2 qu2Var = (qu2) arrayDeque.peek();
            if (qu2Var == null) {
                file = null;
                break;
            }
            File fileMo7332a = qu2Var.mo7332a();
            if (fileMo7332a == null) {
                arrayDeque.pop();
            } else {
                if (fileMo7332a.equals(qu2Var.f29368a) || !fileMo7332a.isDirectory() || arrayDeque.size() >= Integer.MAX_VALUE) {
                    file = fileMo7332a;
                    break;
                }
                arrayDeque.push(m8500c(fileMo7332a));
            }
        }
        if (file == null) {
            this.f37883i = (byte) 2;
        } else {
            this.f37884j = file;
            this.f37883i = (byte) 1;
        }
    }

    /* JADX INFO: renamed from: c */
    public final lu2 m8500c(File file) {
        int iOrdinal = ((ru2) this.f27886l.f3685c).ordinal();
        if (iOrdinal == 0) {
            return new ou2(file);
        }
        if (iOrdinal == 1) {
            return new mu2(file);
        }
        fr2.m3615n();
        return null;
    }
}
