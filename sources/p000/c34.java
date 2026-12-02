package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class c34 {
    public static final b34 Companion = new b34();

    /* JADX INFO: renamed from: b */
    public static final kf4[] f3619b = {o99.m7840K(hj4.f12910j, new zh3((byte) 29))};

    /* JADX INFO: renamed from: a */
    public final List f3620a;

    public /* synthetic */ c34(int i, List list) {
        if (1 == (i & 1)) {
            this.f3620a = list;
        } else {
            s85.m9651F(i, 1, a34.f109a.mo24e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c34) && z14.m12812k(this.f3620a, ((c34) obj).f3620a);
    }

    public final int hashCode() {
        return this.f3620a.hashCode();
    }

    public final String toString() {
        return "InviteUsersRequest(userIds=" + this.f3620a + ")";
    }

    public c34(List list) {
        this.f3620a = list;
    }
}
