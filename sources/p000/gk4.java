package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
@l48
public final class gk4 {
    public static final fk4 Companion = new fk4();

    /* JADX INFO: renamed from: a */
    public final boolean f11323a;

    /* JADX INFO: renamed from: b */
    public final boolean f11324b;

    /* JADX INFO: renamed from: c */
    public final boolean f11325c;

    /* JADX INFO: renamed from: d */
    public final boolean f11326d;

    /* JADX INFO: renamed from: e */
    public final boolean f11327e;

    /* JADX INFO: renamed from: f */
    public final boolean f11328f;

    /* JADX INFO: renamed from: g */
    public final boolean f11329g;

    /* JADX INFO: renamed from: h */
    public final boolean f11330h;

    /* JADX INFO: renamed from: i */
    public final boolean f11331i;

    public /* synthetic */ gk4(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        if (255 != (i & 255)) {
            s85.m9651F(i, 255, ek4.f7876a.mo24e());
            throw null;
        }
        this.f11323a = z;
        this.f11324b = z2;
        this.f11325c = z3;
        this.f11326d = z4;
        this.f11327e = z5;
        this.f11328f = z6;
        this.f11329g = z7;
        this.f11330h = z8;
        if ((i & 256) == 0) {
            this.f11331i = false;
        } else {
            this.f11331i = z9;
        }
    }

    /* JADX INFO: renamed from: a */
    public static gk4 m4126a(gk4 gk4Var) {
        boolean z = gk4Var.f11323a;
        boolean z2 = gk4Var.f11324b;
        boolean z3 = gk4Var.f11326d;
        boolean z4 = gk4Var.f11327e;
        boolean z5 = gk4Var.f11328f;
        boolean z6 = gk4Var.f11329g;
        boolean z7 = gk4Var.f11330h;
        boolean z8 = gk4Var.f11331i;
        gk4Var.getClass();
        return new gk4(z, z2, true, z3, z4, z5, z6, z7, z8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gk4)) {
            return false;
        }
        gk4 gk4Var = (gk4) obj;
        return this.f11323a == gk4Var.f11323a && this.f11324b == gk4Var.f11324b && this.f11325c == gk4Var.f11325c && this.f11326d == gk4Var.f11326d && this.f11327e == gk4Var.f11327e && this.f11328f == gk4Var.f11328f && this.f11329g == gk4Var.f11329g && this.f11330h == gk4Var.f11330h && this.f11331i == gk4Var.f11331i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f11331i) + wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(wv8.m11683b(Boolean.hashCode(this.f11323a) * 31, 31, this.f11324b), 31, this.f11325c), 31, this.f11326d), 31, this.f11327e), 31, this.f11328f), 31, this.f11329g), 31, this.f11330h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LibraryCollectionCapabilities(canAddTracks=");
        sb.append(this.f11323a);
        sb.append(", canRemoveTracks=");
        sb.append(this.f11324b);
        sb.append(", canReorder=");
        tc5.m10157B(sb, this.f11325c, ", canEditMetadata=", this.f11326d, ", canDelete=");
        tc5.m10157B(sb, this.f11327e, ", canShare=", this.f11328f, ", canChangeVisibility=");
        tc5.m10157B(sb, this.f11329g, ", canManageCollaborators=", this.f11330h, ", canInviteCollaborators=");
        return tc5.m10174q(sb, this.f11331i, ")");
    }

    public gk4(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.f11323a = z;
        this.f11324b = z2;
        this.f11325c = z3;
        this.f11326d = z4;
        this.f11327e = z5;
        this.f11328f = z6;
        this.f11329g = z7;
        this.f11330h = z8;
        this.f11331i = z9;
    }
}
