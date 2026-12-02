package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class po5 implements a74 {

    /* JADX INFO: renamed from: a */
    public static final po5 f27583a = new po5();

    /* JADX INFO: renamed from: b */
    public static final g48 f27584b = fy5.m3837z(ng0.Companion.serializer()).mo24e();

    /* JADX INFO: renamed from: c */
    public static final l54 f27585c = yb4.m12578h(new wl5((byte) 13));

    /* JADX WARN: Code duplicated, block: B:107:0x014f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0088  */
    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:86:0x014b  */
    /* JADX WARN: Code duplicated, block: B:99:0x014f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    @Override // p000.a74
    /* JADX INFO: renamed from: c */
    public final Object mo22c(rz1 rz1Var) {
        Long lValueOf;
        b54 b54Var;
        b54 b54Var2;
        Object objM2761a;
        ng0 ng0Var;
        g44 g44Var;
        u54 u54Var;
        Object obj;
        y54 y54Var;
        u54 u54Var2;
        Long lValueOf2;
        s44 s44Var = rz1Var instanceof s44 ? (s44) rz1Var : null;
        if (s44Var == null) {
            px7.m8574k("Avatar appearance requires JSON");
            return null;
        }
        b54 b54VarMo9582l = s44Var.mo9582l();
        if (!z14.m12812k(b54VarMo9582l, r54.INSTANCE)) {
            xk7 xk7Var = og0.f25333a;
            u54 u54Var3 = b54VarMo9582l instanceof u54 ? (u54) b54VarMo9582l : null;
            if (u54Var3 != null) {
                b54 b54Var3 = (b54) u54Var3.get("laneId");
                if ((b54Var3 instanceof y54) && ((y54) b54Var3).mo7800c()) {
                    b54 b54Var4 = (b54) u54Var3.get("revision");
                    if (b54Var4 instanceof y54) {
                        y54 y54Var2 = (y54) b54Var4;
                        if (!y54Var2.mo7800c()) {
                            try {
                                lValueOf = Long.valueOf(c54.m1593i(y54Var2));
                            } catch (u44 unused) {
                                lValueOf = null;
                            }
                            if (lValueOf != null) {
                                if (u54Var3.containsKey("updatedAt")) {
                                    b54 b54Var5 = (b54) u54Var3.get("updatedAt");
                                    if (b54Var5 instanceof y54) {
                                        y54 y54Var3 = (y54) b54Var5;
                                        if (!y54Var3.mo7800c()) {
                                            try {
                                                lValueOf2 = Long.valueOf(c54.m1593i(y54Var3));
                                            } catch (u44 unused2) {
                                                lValueOf2 = null;
                                            }
                                            if (lValueOf2 != null) {
                                                b54Var = (b54) u54Var3.get("frame");
                                                if (b54Var == null) {
                                                    b54Var2 = (b54) u54Var3.get("slots");
                                                    if (b54Var2 != null) {
                                                        if (b54Var2 instanceof g44) {
                                                            g44Var = (g44) b54Var2;
                                                        } else {
                                                            g44Var = null;
                                                        }
                                                        if (g44Var != null) {
                                                            for (b54 b54Var6 : g44Var.f10486i) {
                                                                if (b54Var6 instanceof u54) {
                                                                    u54Var = (u54) b54Var6;
                                                                } else {
                                                                    u54Var = null;
                                                                }
                                                                if (u54Var != null) {
                                                                    obj = u54Var.get("slot");
                                                                    if (obj instanceof y54) {
                                                                        y54Var = (y54) obj;
                                                                    } else {
                                                                        y54Var = null;
                                                                    }
                                                                    if (y54Var == null && !y54Var.mo7800c() && c54.m1590f(y54Var) != null) {
                                                                        b54 b54Var7 = (b54) u54Var.get("instanceId");
                                                                        if ((b54Var7 instanceof y54) && ((y54) b54Var7).mo7800c()) {
                                                                            b54 b54Var8 = (b54) u54Var.get("previewImageUrl");
                                                                            if (!(b54Var8 instanceof y54) || !((y54) b54Var8).mo7800c() || (u54Var.containsKey("rotationDegrees") && !og0.m8008d((b54) u54Var.get("rotationDegrees")))) {
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    try {
                                                        l54 l54Var = f27585c;
                                                        l54Var.getClass();
                                                        objM2761a = l54Var.m2761a(ng0.Companion.serializer(), b54VarMo9582l);
                                                        ng0Var = (ng0) objM2761a;
                                                        if (!og0.m8009e(ng0Var, ng0Var.f23773a)) {
                                                            objM2761a = null;
                                                        }
                                                        return (ng0) objM2761a;
                                                    } catch (m48 | IllegalArgumentException unused3) {
                                                    }
                                                } else {
                                                    if (b54Var instanceof u54) {
                                                        u54Var2 = (u54) b54Var;
                                                    } else {
                                                        u54Var2 = null;
                                                    }
                                                    if (u54Var2 != null && (!u54Var2.containsKey("angleDegrees") || og0.m8008d((b54) u54Var2.get("angleDegrees")))) {
                                                        b54Var2 = (b54) u54Var3.get("slots");
                                                        if (b54Var2 != null) {
                                                            if (b54Var2 instanceof g44) {
                                                                g44Var = (g44) b54Var2;
                                                            } else {
                                                                g44Var = null;
                                                            }
                                                            if (g44Var != null) {
                                                                while (r5.hasNext()) {
                                                                    if (b54Var6 instanceof u54) {
                                                                        u54Var = (u54) b54Var6;
                                                                    } else {
                                                                        u54Var = null;
                                                                    }
                                                                    if (u54Var != null) {
                                                                        obj = u54Var.get("slot");
                                                                        if (obj instanceof y54) {
                                                                            y54Var = (y54) obj;
                                                                        } else {
                                                                            y54Var = null;
                                                                        }
                                                                        if (y54Var == null) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        l54 l54Var2 = f27585c;
                                                        l54Var2.getClass();
                                                        objM2761a = l54Var2.m2761a(ng0.Companion.serializer(), b54VarMo9582l);
                                                        ng0Var = (ng0) objM2761a;
                                                        if (!og0.m8009e(ng0Var, ng0Var.f23773a)) {
                                                            objM2761a = null;
                                                        }
                                                        return (ng0) objM2761a;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    b54Var = (b54) u54Var3.get("frame");
                                    if (b54Var == null) {
                                        b54Var2 = (b54) u54Var3.get("slots");
                                        if (b54Var2 != null) {
                                            if (b54Var2 instanceof g44) {
                                                g44Var = (g44) b54Var2;
                                            } else {
                                                g44Var = null;
                                            }
                                            if (g44Var != null) {
                                                while (r5.hasNext()) {
                                                    if (b54Var6 instanceof u54) {
                                                        u54Var = (u54) b54Var6;
                                                    } else {
                                                        u54Var = null;
                                                    }
                                                    if (u54Var != null) {
                                                        obj = u54Var.get("slot");
                                                        if (obj instanceof y54) {
                                                            y54Var = (y54) obj;
                                                        } else {
                                                            y54Var = null;
                                                        }
                                                        if (y54Var == null) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        l54 l54Var3 = f27585c;
                                        l54Var3.getClass();
                                        objM2761a = l54Var3.m2761a(ng0.Companion.serializer(), b54VarMo9582l);
                                        ng0Var = (ng0) objM2761a;
                                        if (!og0.m8009e(ng0Var, ng0Var.f23773a)) {
                                            objM2761a = null;
                                        }
                                        return (ng0) objM2761a;
                                    }
                                    if (b54Var instanceof u54) {
                                        u54Var2 = (u54) b54Var;
                                    } else {
                                        u54Var2 = null;
                                    }
                                    if (u54Var2 != null) {
                                        b54Var2 = (b54) u54Var3.get("slots");
                                        if (b54Var2 != null) {
                                            if (b54Var2 instanceof g44) {
                                                g44Var = (g44) b54Var2;
                                            } else {
                                                g44Var = null;
                                            }
                                            if (g44Var != null) {
                                                while (r5.hasNext()) {
                                                    if (b54Var6 instanceof u54) {
                                                        u54Var = (u54) b54Var6;
                                                    } else {
                                                        u54Var = null;
                                                    }
                                                    if (u54Var != null) {
                                                        obj = u54Var.get("slot");
                                                        if (obj instanceof y54) {
                                                            y54Var = (y54) obj;
                                                        } else {
                                                            y54Var = null;
                                                        }
                                                        if (y54Var == null) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        l54 l54Var4 = f27585c;
                                        l54Var4.getClass();
                                        objM2761a = l54Var4.m2761a(ng0.Companion.serializer(), b54VarMo9582l);
                                        ng0Var = (ng0) objM2761a;
                                        if (!og0.m8009e(ng0Var, ng0Var.f23773a)) {
                                            objM2761a = null;
                                        }
                                        return (ng0) objM2761a;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: d */
    public final void mo23d(eo2 eo2Var, Object obj) {
        ng0 ng0Var = (ng0) obj;
        a74 a74VarM3837z = fy5.m3837z(ng0.Companion.serializer());
        if (ng0Var == null || !og0.m8009e(ng0Var, ng0Var.f23773a)) {
            ng0Var = null;
        }
        eo2Var.mo152g(a74VarM3837z, ng0Var);
    }

    @Override // p000.a74
    /* JADX INFO: renamed from: e */
    public final g48 mo24e() {
        return f27584b;
    }
}
