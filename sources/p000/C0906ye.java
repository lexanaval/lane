package p000;

import java.util.List;

/* JADX INFO: renamed from: ye */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class C0906ye {
    public static final C0869xe Companion = new C0869xe();

    /* JADX INFO: renamed from: f */
    public static final kf4[] f41725f = {o99.m7840K(hj4.f12910j, new C0450m3((byte) 24)), null, null, null, null};

    /* JADX INFO: renamed from: a */
    public final List f41726a;

    /* JADX INFO: renamed from: b */
    public final long f41727b;

    /* JADX INFO: renamed from: c */
    public final int f41728c;

    /* JADX INFO: renamed from: d */
    public final int f41729d;

    /* JADX INFO: renamed from: e */
    public final int f41730e;

    public /* synthetic */ C0906ye(int i, List list, long j, int i2, int i3, int i4) {
        if (31 != (i & 31)) {
            s85.m9651F(i, 31, C0832we.f38602a.mo24e());
            throw null;
        }
        this.f41726a = list;
        this.f41727b = j;
        this.f41728c = i2;
        this.f41729d = i3;
        this.f41730e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0906ye)) {
            return false;
        }
        C0906ye c0906ye = (C0906ye) obj;
        return z14.m12812k(this.f41726a, c0906ye.f41726a) && this.f41727b == c0906ye.f41727b && this.f41728c == c0906ye.f41728c && this.f41729d == c0906ye.f41729d && this.f41730e == c0906ye.f41730e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f41730e) + tc5.m10160c(this.f41729d, tc5.m10160c(this.f41728c, tc5.m10161d(this.f41726a.hashCode() * 31, 31, this.f41727b), 31), 31);
    }

    public final String toString() {
        return "AlbumTrackPage(items=" + this.f41726a + ", totalItems=" + this.f41727b + ", page=" + this.f41728c + ", pageSize=" + this.f41729d + ", totalPages=" + this.f41730e + ")";
    }

    public C0906ye(List list, long j, int i, int i2, int i3) {
        this.f41726a = list;
        this.f41727b = j;
        this.f41728c = i;
        this.f41729d = i2;
        this.f41730e = i3;
    }
}
