package p000;

import android.content.res.AssetManager;
import android.os.Build;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.Serializable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class h52 {

    /* JADX INFO: renamed from: a */
    public final Executor f12183a;

    /* JADX INFO: renamed from: b */
    public final l87 f12184b;

    /* JADX INFO: renamed from: c */
    public final byte[] f12185c;

    /* JADX INFO: renamed from: d */
    public final File f12186d;

    /* JADX INFO: renamed from: e */
    public final String f12187e;

    /* JADX INFO: renamed from: f */
    public boolean f12188f = false;

    /* JADX INFO: renamed from: g */
    public y52[] f12189g;

    /* JADX INFO: renamed from: h */
    public byte[] f12190h;

    public h52(AssetManager assetManager, Executor executor, l87 l87Var, String str, File file) {
        byte[] bArr;
        this.f12183a = executor;
        this.f12184b = l87Var;
        this.f12187e = str;
        this.f12186d = file;
        int i = Build.VERSION.SDK_INT;
        if (i < 31) {
            switch (i) {
                case 26:
                    bArr = C0863x8.f39936o;
                    break;
                case 27:
                    bArr = C0863x8.f39935n;
                    break;
                case 28:
                case 29:
                case 30:
                    bArr = C0863x8.f39934m;
                    break;
                default:
                    bArr = null;
                    break;
            }
        } else {
            bArr = C0863x8.f39933l;
        }
        this.f12185c = bArr;
    }

    /* JADX INFO: renamed from: a */
    public final FileInputStream m4381a(AssetManager assetManager, String str) {
        try {
            return assetManager.openFd(str).createInputStream();
        } catch (FileNotFoundException e) {
            String message = e.getMessage();
            if (message == null || !message.contains("compressed")) {
                return null;
            }
            this.f12184b.mo2119j();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m4382b(final int i, final Serializable serializable) {
        this.f12183a.execute(new Runnable() { // from class: g52
            @Override // java.lang.Runnable
            public final void run() {
                this.f10509i.f12184b.mo2115e(i, serializable);
            }
        });
    }
}
