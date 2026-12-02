package p000;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f02 implements dv1 {

    /* JADX INFO: renamed from: a */
    public final Context f8643a;

    /* JADX INFO: renamed from: b */
    public final ArrayList f8644b;

    /* JADX INFO: renamed from: c */
    public final dv1 f8645c;

    /* JADX INFO: renamed from: d */
    public vt2 f8646d;

    /* JADX INFO: renamed from: e */
    public q70 f8647e;

    /* JADX INFO: renamed from: f */
    public dm1 f8648f;

    /* JADX INFO: renamed from: g */
    public dv1 f8649g;

    /* JADX INFO: renamed from: h */
    public kb9 f8650h;

    /* JADX INFO: renamed from: i */
    public av1 f8651i;

    /* JADX INFO: renamed from: j */
    public je7 f8652j;

    /* JADX INFO: renamed from: k */
    public dv1 f8653k;

    public f02(Context context, dv1 dv1Var) {
        this.f8643a = context.getApplicationContext();
        dv1Var.getClass();
        this.f8645c = dv1Var;
        this.f8644b = new ArrayList();
    }

    @Override // p000.dv1
    /* JADX INFO: renamed from: a */
    public final long mo630a(fv1 fv1Var) {
        dv1 dv1Var;
        du4.m2560t(this.f8653k == null);
        Uri uri = fv1Var.f10059a;
        String scheme = uri.getScheme();
        String str = fh9.f9454a;
        String scheme2 = uri.getScheme();
        boolean zIsEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.f8643a;
        if (zIsEmpty || Objects.equals(scheme2, "file")) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.f8646d == null) {
                    vt2 vt2Var = new vt2(false);
                    this.f8646d = vt2Var;
                    m3221c(vt2Var);
                }
                dv1Var = this.f8646d;
                this.f8653k = dv1Var;
            } else {
                if (this.f8647e == null) {
                    q70 q70Var = new q70(context);
                    this.f8647e = q70Var;
                    m3221c(q70Var);
                }
                dv1Var = this.f8647e;
                this.f8653k = dv1Var;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f8647e == null) {
                q70 q70Var2 = new q70(context);
                this.f8647e = q70Var2;
                m3221c(q70Var2);
            }
            dv1Var = this.f8647e;
            this.f8653k = dv1Var;
        } else if ("content".equals(scheme)) {
            if (this.f8648f == null) {
                dm1 dm1Var = new dm1(context);
                this.f8648f = dm1Var;
                m3221c(dm1Var);
            }
            dv1Var = this.f8648f;
            this.f8653k = dv1Var;
        } else {
            boolean zEquals = "rtmp".equals(scheme);
            dv1 dv1Var2 = this.f8645c;
            if (zEquals) {
                dv1Var = this.f8649g;
                if (dv1Var == null) {
                    try {
                        dv1 dv1Var3 = (dv1) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.f8649g = dv1Var3;
                        m3221c(dv1Var3);
                    } catch (ClassNotFoundException unused) {
                        C0863x8.m11952a0("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e) {
                        b85.m943m("Error instantiating RTMP extension", e);
                        return 0L;
                    }
                    dv1 dv1Var4 = this.f8649g;
                    if (dv1Var4 == null) {
                        this.f8649g = dv1Var2;
                    } else {
                        dv1Var2 = dv1Var4;
                    }
                    dv1Var = dv1Var2;
                }
                this.f8653k = dv1Var;
            } else if ("udp".equals(scheme)) {
                if (this.f8650h == null) {
                    kb9 kb9Var = new kb9();
                    this.f8650h = kb9Var;
                    m3221c(kb9Var);
                }
                dv1Var = this.f8650h;
                this.f8653k = dv1Var;
            } else if ("data".equals(scheme)) {
                if (this.f8651i == null) {
                    av1 av1Var = new av1(false);
                    this.f8651i = av1Var;
                    m3221c(av1Var);
                }
                dv1Var = this.f8651i;
                this.f8653k = dv1Var;
            } else if ("rawresource".equals(scheme) || "android.resource".equals(scheme)) {
                if (this.f8652j == null) {
                    je7 je7Var = new je7(context);
                    this.f8652j = je7Var;
                    m3221c(je7Var);
                }
                dv1Var = this.f8652j;
                this.f8653k = dv1Var;
            } else {
                this.f8653k = dv1Var2;
                dv1Var = dv1Var2;
            }
        }
        return dv1Var.mo630a(fv1Var);
    }

    @Override // p000.dv1
    /* JADX INFO: renamed from: b */
    public final void mo2577b() {
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public final void m3221c(dv1 dv1Var) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f8644b;
            if (i >= arrayList.size()) {
                return;
            }
            if (arrayList.get(i) != null) {
                px7.m8567c();
                return;
            } else {
                dv1Var.mo2577b();
                i++;
            }
        }
    }

    @Override // p000.dv1
    public final void close() {
        dv1 dv1Var = this.f8653k;
        if (dv1Var != null) {
            try {
                dv1Var.close();
            } finally {
                this.f8653k = null;
            }
        }
    }

    @Override // p000.dv1
    public final int read(byte[] bArr, int i, int i2) {
        dv1 dv1Var = this.f8653k;
        dv1Var.getClass();
        return dv1Var.read(bArr, i, i2);
    }
}
