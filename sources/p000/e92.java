package p000;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e92 {

    /* JADX INFO: renamed from: a */
    public final String f7347a;

    /* JADX INFO: renamed from: b */
    public final long[] f7348b = new long[2];

    /* JADX INFO: renamed from: c */
    public final ArrayList f7349c = new ArrayList(2);

    /* JADX INFO: renamed from: d */
    public final ArrayList f7350d = new ArrayList(2);

    /* JADX INFO: renamed from: e */
    public boolean f7351e;

    /* JADX INFO: renamed from: f */
    public boolean f7352f;

    /* JADX INFO: renamed from: g */
    public d92 f7353g;

    /* JADX INFO: renamed from: h */
    public int f7354h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ h92 f7355i;

    public e92(h92 h92Var, String str) {
        this.f7355i = h92Var;
        this.f7347a = str;
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i = 0; i < 2; i++) {
            sb.append(i);
            this.f7349c.add(this.f7355i.f12382i.m4804e(sb.toString()));
            sb.append(".tmp");
            this.f7350d.add(this.f7355i.f12382i.m4804e(sb.toString()));
            sb.setLength(length);
        }
    }

    /* JADX INFO: renamed from: a */
    public final f92 m2866a() {
        if (!this.f7351e || this.f7353g != null || this.f7352f) {
            return null;
        }
        ArrayList arrayList = this.f7349c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            h92 h92Var = this.f7355i;
            if (i >= size) {
                this.f7354h++;
                return new f92(h92Var, this);
            }
            if (!h92Var.f12398y.m6397u((hz5) arrayList.get(i))) {
                try {
                    h92Var.m4467y(this);
                } catch (IOException unused) {
                }
                return null;
            }
            i++;
        }
    }
}
