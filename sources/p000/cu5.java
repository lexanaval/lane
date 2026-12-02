package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cu5 extends su5 {

    /* JADX INFO: renamed from: c */
    public static final cu5 f5115c = new cu5(0, 3, 1);

    @Override // p000.su5
    /* JADX INFO: renamed from: a */
    public final void mo626a(ob1 ob1Var, InterfaceC0445lz interfaceC0445lz, jc8 jc8Var, xl7 xl7Var, tu5 tu5Var) {
        dz3 dz3Var;
        gc8 gc8Var = (gc8) ob1Var.m7934d(1);
        e93 e93Var = (e93) ob1Var.m7934d(0);
        lw2 lw2Var = (lw2) ob1Var.m7934d(2);
        jc8 jc8VarM4015g = gc8Var.m4015g();
        if (tu5Var != null) {
            try {
                dz3Var = new dz3((Object) tu5Var, (Object) jc8Var, (byte) 20);
            } catch (Throwable th) {
                jc8VarM4015g.m5587e(false);
                throw th;
            }
        } else {
            dz3Var = null;
        }
        if (!lw2Var.f20476f.m10808M()) {
            xi1.m12177a("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        lw2Var.f20475e.m10807L(interfaceC0445lz, jc8VarM4015g, xl7Var, dz3Var);
        jc8VarM4015g.m5587e(true);
        jc8Var.m5586d();
        e93Var.getClass();
        jc8Var.m5606z(gc8Var, gc8Var.m4012a(e93Var));
        jc8Var.m5591j();
    }
}
