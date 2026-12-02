package p000;

import android.content.res.Resources;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a78 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f315i;

    public /* synthetic */ a78(byte b) {
        this.f315i = b;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:60:0x0122  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        int iOffsetByCodePoints;
        byte b = this.f315i;
        boolean z = true;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7093k(o38Var, 0);
                return dc9Var;
            case 1:
                return dc9Var;
            case 2:
                return dc9Var;
            case 3:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7084b(o38Var2);
                return dc9Var;
            case 4:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7093k(o38Var3, 0);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7093k(o38Var4, 0);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7093k(o38Var5, 0);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                o38 o38Var6 = (o38) obj;
                o38Var6.getClass();
                m38.m7093k(o38Var6, 0);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                o38 o38Var7 = (o38) obj;
                o38Var7.getClass();
                m38.m7084b(o38Var7);
                return dc9Var;
            case 9:
                o38 o38Var8 = (o38) obj;
                o38Var8.getClass();
                m38.m7084b(o38Var8);
                return dc9Var;
            case 10:
                o38 o38Var9 = (o38) obj;
                o38Var9.getClass();
                m38.m7093k(o38Var9, 0);
                return dc9Var;
            case 11:
                o38 o38Var10 = (o38) obj;
                o38Var10.getClass();
                m38.m7084b(o38Var10);
                return dc9Var;
            case 12:
                z64[] z64VarArr = m38.f20786a;
                n38 n38Var = l38.f19083m;
                z64 z64Var = m38.f20786a[5];
                Boolean bool = Boolean.TRUE;
                n38Var.getClass();
                ((o38) obj).mo1515a(n38Var, bool);
                return dc9Var;
            case 13:
                return dc9Var;
            case 14:
                Resources resources = (Resources) obj;
                resources.getClass();
                if ((resources.getConfiguration().uiMode & 48) != 32) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 15:
                ((Float) obj).getClass();
                return dc9Var;
            case 16:
                ((Integer) obj).intValue();
                return pt8.f27871a;
            case 17:
                nu8 nu8Var = (nu8) obj;
                String str = nu8Var.f24415g.f32825j;
                long j = nu8Var.f24414f;
                int i = dx8.f6869c;
                int i2 = (int) (j & 4294967295L);
                if (i2 <= 0) {
                    iOffsetByCodePoints = -1;
                } else {
                    vm2 vm2VarM12761o = yy4.m12761o();
                    if (vm2VarM12761o != null) {
                        int iM11070b = vm2VarM12761o.m11070b(str, i2 - 1);
                        if (iM11070b >= 0) {
                            iOffsetByCodePoints = iM11070b;
                        } else if (i2 <= 0) {
                            iOffsetByCodePoints = -1;
                        } else {
                            iOffsetByCodePoints = Character.offsetByCodePoints(str, i2, -1);
                        }
                    } else if (i2 > 0) {
                        iOffsetByCodePoints = Character.offsetByCodePoints(str, i2, -1);
                    } else {
                        iOffsetByCodePoints = -1;
                    }
                }
                if (iOffsetByCodePoints != -1) {
                    return new z32(((int) (nu8Var.f24414f & 4294967295L)) - iOffsetByCodePoints, 0);
                }
                return null;
            case 18:
                nu8 nu8Var2 = (nu8) obj;
                String str2 = nu8Var2.f24415g.f32825j;
                long j2 = nu8Var2.f24414f;
                int i3 = dx8.f6869c;
                int iM12759m = yy4.m12759m((int) (j2 & 4294967295L), str2);
                if (iM12759m != -1) {
                    return new z32(0, iM12759m - ((int) (nu8Var2.f24414f & 4294967295L)));
                }
                return null;
            case 19:
                nu8 nu8Var3 = (nu8) obj;
                Integer numM7720e = nu8Var3.m7720e();
                if (numM7720e == null) {
                    return null;
                }
                int iIntValue = numM7720e.intValue();
                long j3 = nu8Var3.f24414f;
                int i4 = dx8.f6869c;
                return new z32(((int) (j3 & 4294967295L)) - iIntValue, 0);
            case 20:
                nu8 nu8Var4 = (nu8) obj;
                Integer numM7719d = nu8Var4.m7719d();
                if (numM7719d == null) {
                    return null;
                }
                int iIntValue2 = numM7719d.intValue();
                long j4 = nu8Var4.f24414f;
                int i5 = dx8.f6869c;
                return new z32(0, iIntValue2 - ((int) (j4 & 4294967295L)));
            case 21:
                nu8 nu8Var5 = (nu8) obj;
                Integer numM7718c = nu8Var5.m7718c();
                if (numM7718c == null) {
                    return null;
                }
                int iIntValue3 = numM7718c.intValue();
                long j5 = nu8Var5.f24414f;
                int i6 = dx8.f6869c;
                return new z32(((int) (j5 & 4294967295L)) - iIntValue3, 0);
            case 22:
                nu8 nu8Var6 = (nu8) obj;
                Integer numM7717b = nu8Var6.m7717b();
                if (numM7717b == null) {
                    return null;
                }
                int iIntValue4 = numM7717b.intValue();
                long j6 = nu8Var6.f24414f;
                int i7 = dx8.f6869c;
                return new z32(0, iIntValue4 - ((int) (j6 & 4294967295L)));
            case 23:
                List list = (List) obj;
                Object obj2 = list.get(1);
                obj2.getClass();
                bv5 bv5Var = ((Boolean) obj2).booleanValue() ? bv5.f3294i : bv5.f3295j;
                Object obj3 = list.get(0);
                obj3.getClass();
                return new ru8(bv5Var, ((Float) obj3).floatValue());
            case 24:
                return dc9Var;
            case 25:
                if (((uj7) obj) != null) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 26:
            case 28:
                return dc9Var;
            case 27:
            default:
                return dc9Var;
        }
    }
}
