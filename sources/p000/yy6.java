package p000;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yy6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42531i;

    public /* synthetic */ yy6(byte b) {
        this.f42531i = b;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0145  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        String str;
        byte b = this.f42531i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, jd4.m5641b(mc4.f21436P7, new Object[0]));
                return dc9Var;
            case 1:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7089g(o38Var2, jd4.m5641b(mc4.f21887t0, new Object[0]));
                return dc9Var;
            case 2:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) / 23.0f;
                oa1 oa1VarMo194y0 = md2Var.mo194y0();
                long jM7889E = oa1VarMo194y0.m7889E();
                oa1VarMo194y0.m7923v().mo9341i();
                try {
                    ((ct7) oa1VarMo194y0.f25076j).m2128u(0L, fIntBitsToFloat, fIntBitsToFloat);
                    md2.m7147Z0(md2Var, (C0951zm) nz6.f24607b.getValue(), bc1.f2451e, 0.0f, new vl8(0.9f, 0.0f, 0, 0, null, 30), 52);
                    return dc9Var;
                } finally {
                    ov6.m8194v(oa1VarMo194y0, jM7889E);
                }
            case 3:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7084b(o38Var3);
                return dc9Var;
            case 4:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7093k(o38Var4, 0);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7089g(o38Var5, jd4.m5641b(mc4.f21864r9, new Object[0]));
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                o38 o38Var6 = (o38) obj;
                o38Var6.getClass();
                m38.m7093k(o38Var6, 0);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                o38 o38Var7 = (o38) obj;
                o38Var7.getClass();
                m38.m7089g(o38Var7, jd4.m5641b(mc4.f21436P7, new Object[0]));
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                o38 o38Var8 = (o38) obj;
                o38Var8.getClass();
                m38.m7089g(o38Var8, jd4.m5641b(mc4.f21578Z, new Object[0]));
                return dc9Var;
            case 9:
                md2 md2Var2 = (md2) obj;
                md2Var2.getClass();
                long j = d07.f5327a;
                float fMo859r0 = md2Var2.mo859r0(1.5f);
                md2.m7142N0(md2Var2, j, 0L, 0L, (((long) Float.floatToRawIntBits(fMo859r0)) << 32) | (((long) Float.floatToRawIntBits(fMo859r0)) & 4294967295L), new vl8(md2Var2.mo859r0(1.3f), 0.0f, 0, 0, null, 30), 230);
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)) * 0.25f;
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) * 0.27f;
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)) * 0.19f;
                float fIntBitsToFloat5 = Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) * 0.45f;
                float f = fIntBitsToFloat3 + fIntBitsToFloat5;
                md2.m7139F0(md2Var2, j, (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), md2Var2.mo859r0(1.2f), 0, 496);
                float f2 = fIntBitsToFloat2 + fIntBitsToFloat4;
                md2.m7139F0(md2Var2, j, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), md2Var2.mo859r0(1.2f), 0, 496);
                float f3 = (fIntBitsToFloat5 / 2.0f) + fIntBitsToFloat3;
                md2.m7139F0(md2Var2, j, (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), md2Var2.mo859r0(1.2f), 0, 496);
                long jFloatToRawIntBits = Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)) * 0.59f);
                long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L;
                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) & 4294967295L);
                float fMo859r1 = md2Var2.mo859r0(0.7f);
                md2.m7142N0(md2Var2, j, jFloatToRawIntBits2 | (jFloatToRawIntBits << 32), jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(fMo859r1)) << 32) | (((long) Float.floatToRawIntBits(fMo859r1)) & 4294967295L), new vl8(md2Var2.mo859r0(1.2f), 0.0f, 0, 0, null, 30), 224);
                md2.m7139F0(md2Var2, j, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)) * 0.71f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) * 0.59f)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)) * 0.81f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) * 0.81f)) & 4294967295L), md2Var2.mo859r0(1.0f), 0, 496);
                return dc9Var;
            case 10:
                long jLongValue = ((Long) obj).longValue();
                return Long.valueOf(ce7.f4136j.mo1132g(jLongValue / 2, jLongValue + 1));
            case 11:
                ox5 ox5Var = (ox5) obj;
                ox5Var.getClass();
                return (Iterable) ox5Var.f26456i;
            case 12:
                long jLongValue2 = ((Long) obj).longValue();
                return Long.valueOf(ce7.f4136j.mo1132g(jLongValue2 / 2, jLongValue2 + 1));
            case 13:
                o38 o38Var9 = (o38) obj;
                o38Var9.getClass();
                m38.m7089g(o38Var9, jd4.m5641b(mc4.f21451Q7, new Object[0]));
                m38.m7096n(o38Var9, da7.f5780d);
                return dc9Var;
            case 14:
                ((o38) obj).getClass();
                return dc9Var;
            case 15:
                o38 o38Var10 = (o38) obj;
                o38Var10.getClass();
                m38.m7093k(o38Var10, 0);
                return dc9Var;
            case 16:
                o38 o38Var11 = (o38) obj;
                o38Var11.getClass();
                m38.m7093k(o38Var11, 0);
                return dc9Var;
            case 17:
                o38 o38Var12 = (o38) obj;
                o38Var12.getClass();
                m38.m7084b(o38Var12);
                return dc9Var;
            case 18:
                Context context = (Context) obj;
                List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain"), 0);
                ArrayList arrayList = new ArrayList(listQueryIntentActivities.size());
                int size = listQueryIntentActivities.size();
                for (int i = 0; i < size; i++) {
                    ResolveInfo resolveInfo = listQueryIntentActivities.get(i);
                    ResolveInfo resolveInfo2 = resolveInfo;
                    if (context.getPackageName().equals(resolveInfo2.activityInfo.packageName)) {
                        arrayList.add(resolveInfo);
                    } else {
                        ActivityInfo activityInfo = resolveInfo2.activityInfo;
                        if (activityInfo.exported && ((str = activityInfo.permission) == null || context.checkSelfPermission(str) == 0)) {
                            arrayList.add(resolveInfo);
                        }
                    }
                }
                return arrayList;
            case 19:
                k44 k44Var = (k44) obj;
                k44Var.getClass();
                k44Var.f17273c = true;
                return dc9Var;
            case 20:
                InterfaceC0180es interfaceC0180es = (InterfaceC0180es) obj;
                interfaceC0180es.getClass();
                int i2 = ((f57) interfaceC0180es.mo6383d()).ordinal() <= ((f57) interfaceC0180es.mo6382b()).ordinal() ? -1 : 1;
                return iz1.m5348R(op2.m8102g(x11.m11780Q(240, 0, null, 6), new xz2(i2, (byte) 11)).m10355a(op2.m8099d(x11.m11780Q(200, 0, null, 6), 2)), op2.m8104i(x11.m11780Q(220, 0, null, 6), new xz2(i2, (byte) 12)).m6384a(op2.m8100e(x11.m11780Q(170, 0, null, 6), 2)));
            case 21:
                o38 o38Var13 = (o38) obj;
                o38Var13.getClass();
                m38.m7084b(o38Var13);
                return dc9Var;
            case 22:
                yp0 yp0Var = (yp0) obj;
                yp0Var.getClass();
                return yp0Var.f42175a.f37393a;
            case 23:
                o38 o38Var14 = (o38) obj;
                o38Var14.getClass();
                m38.m7084b(o38Var14);
                return dc9Var;
            case 24:
                o38 o38Var15 = (o38) obj;
                o38Var15.getClass();
                m38.m7093k(o38Var15, 0);
                return dc9Var;
            case 25:
                o38 o38Var16 = (o38) obj;
                o38Var16.getClass();
                m38.m7089g(o38Var16, jd4.m5641b(mc4.f21208A4, new Object[0]));
                return dc9Var;
            case 26:
                o38 o38Var17 = (o38) obj;
                o38Var17.getClass();
                m38.m7084b(o38Var17);
                return dc9Var;
            case 27:
                o38 o38Var18 = (o38) obj;
                o38Var18.getClass();
                m38.m7089g(o38Var18, jd4.m5641b(mc4.f21439Pa, new Object[0]));
                return dc9Var;
            case 28:
                o38 o38Var19 = (o38) obj;
                o38Var19.getClass();
                m38.m7084b(o38Var19);
                return dc9Var;
            default:
                yp0 yp0Var2 = (yp0) obj;
                yp0Var2.getClass();
                return yp0Var2.f42175a.f37393a;
        }
    }
}
