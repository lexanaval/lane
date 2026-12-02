package p000;

import android.graphics.Typeface;
import android.os.LocaleList;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;

/* JADX INFO: renamed from: wm */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0840wm implements vx5 {

    /* JADX INFO: renamed from: i */
    public final String f38943i;

    /* JADX INFO: renamed from: j */
    public final lx8 f38944j;

    /* JADX INFO: renamed from: k */
    public final List f38945k;

    /* JADX INFO: renamed from: l */
    public final List f38946l;

    /* JADX INFO: renamed from: m */
    public final j03 f38947m;

    /* JADX INFO: renamed from: n */
    public final e42 f38948n;

    /* JADX INFO: renamed from: o */
    public final C0510nq f38949o;

    /* JADX INFO: renamed from: p */
    public final CharSequence f38950p;

    /* JADX INFO: renamed from: q */
    public final he4 f38951q;

    /* JADX INFO: renamed from: r */
    public j05 f38952r;

    /* JADX INFO: renamed from: s */
    public final boolean f38953s;

    /* JADX INFO: renamed from: t */
    public final byte f38954t;

    /* JADX INFO: renamed from: u */
    public final int f38955u;

    /* JADX WARN: Code duplicated, block: B:186:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:188:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:189:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:192:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:193:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:199:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:206:0x041e  */
    /* JADX WARN: Code duplicated, block: B:208:0x0422  */
    /* JADX WARN: Code duplicated, block: B:211:0x0430  */
    /* JADX WARN: Code duplicated, block: B:213:0x0436  */
    /* JADX WARN: Code duplicated, block: B:215:0x043c  */
    /* JADX WARN: Code duplicated, block: B:220:0x0452  */
    /* JADX WARN: Code duplicated, block: B:221:0x0455  */
    /* JADX WARN: Code duplicated, block: B:224:0x045b  */
    /* JADX WARN: Code duplicated, block: B:225:0x045e  */
    /* JADX WARN: Code duplicated, block: B:227:0x0476  */
    /* JADX WARN: Code duplicated, block: B:230:0x047b  */
    /* JADX WARN: Code duplicated, block: B:232:0x048b  */
    /* JADX WARN: Code duplicated, block: B:234:0x0495  */
    /* JADX WARN: Code duplicated, block: B:240:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:241:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:243:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:244:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:247:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:248:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:250:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:251:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:253:0x051c  */
    /* JADX WARN: Code duplicated, block: B:256:0x052d  */
    /* JADX WARN: Code duplicated, block: B:258:0x0539  */
    /* JADX WARN: Code duplicated, block: B:260:0x0540  */
    /* JADX WARN: Code duplicated, block: B:266:0x054e  */
    /* JADX WARN: Code duplicated, block: B:270:0x0558  */
    /* JADX WARN: Code duplicated, block: B:277:0x0567  */
    /* JADX WARN: Code duplicated, block: B:280:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:282:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:284:0x05b4  */
    /* JADX WARN: Code duplicated, block: B:286:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:288:0x05e4 A[LOOP:8: B:287:0x05e2->B:288:0x05e4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0095  */
    /* JADX WARN: Code duplicated, block: B:291:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:293:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:295:0x0606  */
    /* JADX WARN: Code duplicated, block: B:297:0x060a  */
    /* JADX WARN: Code duplicated, block: B:298:0x0613  */
    /* JADX WARN: Code duplicated, block: B:29:0x0097  */
    /* JADX WARN: Code duplicated, block: B:300:0x061d  */
    /* JADX WARN: Code duplicated, block: B:302:0x0631  */
    /* JADX WARN: Code duplicated, block: B:311:0x0654  */
    /* JADX WARN: Code duplicated, block: B:316:0x0671  */
    /* JADX WARN: Code duplicated, block: B:318:0x067d  */
    /* JADX WARN: Code duplicated, block: B:320:0x0683  */
    /* JADX WARN: Code duplicated, block: B:372:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:377:0x07bd  */
    /* JADX WARN: Code duplicated, block: B:379:0x07c4  */
    /* JADX WARN: Code duplicated, block: B:381:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:383:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:397:0x0826  */
    /* JADX WARN: Code duplicated, block: B:401:0x0833  */
    /* JADX WARN: Code duplicated, block: B:403:0x0844  */
    /* JADX WARN: Code duplicated, block: B:406:0x084e A[LOOP:6: B:405:0x084c->B:406:0x084e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:409:0x085f  */
    /* JADX WARN: Code duplicated, block: B:411:0x086a  */
    /* JADX WARN: Code duplicated, block: B:413:0x0877 A[LOOP:7: B:412:0x0875->B:413:0x0877, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:416:0x0884  */
    /* JADX WARN: Code duplicated, block: B:420:0x0896  */
    /* JADX WARN: Code duplicated, block: B:432:0x0551 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:449:0x0643 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:411:0x086a, please report this as an issue */
    public C0840wm(String str, lx8 lx8Var, List list, List list2, j03 j03Var, e42 e42Var, boolean z) throws Throwable {
        boolean zBooleanValue;
        byte b;
        Object obj;
        C0803vm c0803vm;
        Typeface typeface;
        CharSequence charSequence;
        Spannable spannableString;
        ff8 ff8Var;
        xx5 xx5Var;
        j56 j56Var;
        boolean z2;
        lo4 lo4Var;
        float fM2011R;
        int length;
        int i;
        boolean z3;
        boolean z4;
        int i2;
        hw8 hw8Var;
        e42 e42Var2;
        ArrayList arrayList;
        int size;
        int i3;
        k03 k03Var;
        ff8 ff8Var2;
        t87 t87Var;
        int size2;
        int i4;
        int[] iArr;
        int size3;
        int i5;
        int i6;
        int i7;
        int i8;
        int size4;
        ff8 ff8VarM3499c;
        int i9;
        ArrayList arrayList2;
        ff8 ff8Var3;
        int i10;
        int i11;
        int i12;
        int size5;
        int i13;
        boolean z5;
        e42 e42Var3;
        hw8 hw8Var2;
        int size6;
        int i14;
        int i15;
        C0662rt c0662rt;
        long j;
        int size7;
        int i16;
        C0662rt c0662rt2;
        InterfaceC0550ot interfaceC0550ot;
        int i17;
        int i18;
        int i19;
        C0662rt c0662rt3;
        Object obj2;
        int i20;
        int i21;
        e42 e42Var4;
        int i22;
        int i23;
        C0662rt c0662rt4;
        Object obj3;
        ff8 ff8Var4;
        long j2;
        long j3;
        int i24;
        long jM9445b;
        float f;
        float fM9446c;
        long jM9445b2;
        float fM9446c2;
        t46 t46Var;
        CharSequence charSequence2;
        t46 t46Var2;
        Locale locale;
        this.f38943i = str;
        this.f38944j = lx8Var;
        this.f38945k = list;
        this.f38946l = list2;
        this.f38947m = j03Var;
        this.f38948n = e42Var;
        float fMo184b = e42Var.mo184b();
        C0510nq c0510nq = new C0510nq(1);
        ((TextPaint) c0510nq).density = fMo184b;
        c0510nq.f24209b = ms8.f22727b;
        c0510nq.f24210c = (byte) 3;
        c0510nq.f24211d = g78.f10681d;
        this.f38949o = c0510nq;
        boolean zM12762p = yy4.m12762p(lx8Var);
        ff8 ff8Var5 = lx8Var.f20533a;
        xx5 xx5Var2 = lx8Var.f20534b;
        if (zM12762p) {
            b0a b0aVar = ym2.f42058a;
            b0a b0aVar2 = ym2.f42058a;
            jg8 jg8VarM810q = (jg8) b0aVar2.f1944i;
            if (jg8VarM810q == null) {
                if (vm2.m11069d()) {
                    jg8VarM810q = b0aVar2.m810q();
                    b0aVar2.f1944i = jg8VarM810q;
                } else {
                    jg8VarM810q = dz0.f6923i;
                }
            }
            zBooleanValue = ((Boolean) jg8VarM810q.getValue()).booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.f38953s = zBooleanValue;
        int i25 = xx5Var2.f41017b;
        bt4 bt4Var = ff8Var5.f9326k;
        if (i25 == 4) {
            b = 2;
        } else if (i25 == 5) {
            b = 3;
        } else if (i25 == 1) {
            b = 0;
        } else if (i25 == 2) {
            b = 1;
        } else {
            if (i25 != 3 && i25 != 0) {
                fr2.m3619r("Invalid TextDirection.");
                throw null;
            }
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((bt4Var == null || (locale = bt4Var.m1318a().f1636a) == null) ? Locale.getDefault() : locale);
            if (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) {
                b = 2;
            } else {
                b = 3;
            }
        }
        this.f38954t = b;
        this.f38955u = -1;
        C0803vm c0803vm2 = new C0803vm(this, (byte) 0);
        bx8 bx8Var = xx5Var2.f41024i;
        bx8Var = bx8Var == null ? bx8.f3419c : bx8Var;
        c0510nq.setFlags(bx8Var.f3422b ? c0510nq.getFlags() | 128 : c0510nq.getFlags() & (-129));
        int i26 = bx8Var.f3421a;
        if (i26 == 1) {
            c0510nq.setFlags(c0510nq.getFlags() | 64);
            c0510nq.setHinting(0);
        } else if (i26 == 2) {
            c0510nq.getFlags();
            c0510nq.setHinting(1);
        } else if (i26 == 3) {
            c0510nq.getFlags();
            c0510nq.setHinting(0);
        } else {
            c0510nq.getFlags();
        }
        int size8 = list.size();
        int i27 = 0;
        while (true) {
            if (i27 >= size8) {
                obj = null;
                break;
            }
            obj = list.get(i27);
            if (((C0662rt) obj).f31100a instanceof ff8) {
                break;
            } else {
                i27++;
            }
        }
        boolean z6 = obj != null;
        long j4 = ff8Var5.f9317b;
        p13 p13Var = ff8Var5.f9318c;
        j13 j13Var = ff8Var5.f9319d;
        String str2 = ff8Var5.f9322g;
        bt4 bt4Var2 = ff8Var5.f9326k;
        dw8 dw8Var = ff8Var5.f9316a;
        ew8 ew8Var = ff8Var5.f9325j;
        long j5 = ff8Var5.f9323h;
        long jM9445b3 = rx8.m9445b(j4);
        boolean z7 = z6;
        if (sx8.m9962a(jM9445b3, 4294967296L)) {
            c0510nq.setTextSize(e42Var.mo851S0(j4));
        } else if (sx8.m9962a(jM9445b3, 8589934592L)) {
            c0510nq.setTextSize(rx8.m9446c(j4) * c0510nq.getTextSize());
        }
        k03 k03Var2 = ff8Var5.f9321f;
        if (k03Var2 == null && j13Var == null && p13Var == null) {
            c0803vm = c0803vm2;
        } else {
            p13 p13Var2 = p13Var == null ? p13.f26601m : p13Var;
            int i28 = j13Var != null ? j13Var.f15492a : 0;
            k13 k13Var = ff8Var5.f9320e;
            int i29 = k13Var != null ? k13Var.f17131a : 65535;
            c0803vm = c0803vm2;
            C0840wm c0840wm = (C0840wm) c0803vm.f37259j;
            da9 da9VarM7394c = ((n03) c0840wm.f38947m).m7394c(k03Var2, p13Var2, i28, i29);
            if (da9VarM7394c instanceof ca9) {
                Object obj4 = ((ca9) da9VarM7394c).f3990i;
                obj4.getClass();
                typeface = (Typeface) obj4;
            } else {
                j05 j05Var = new j05(da9VarM7394c, c0840wm.f38952r);
                c0840wm.f38952r = j05Var;
                Object obj5 = j05Var.f15464l;
                obj5.getClass();
                typeface = (Typeface) obj5;
            }
            c0510nq.setTypeface(typeface);
        }
        if (bt4Var2 != null) {
            bt4 bt4Var3 = bt4.f3227k;
            if (!bt4Var2.equals(i46.f13744a.m7926y())) {
                ArrayList arrayList3 = new ArrayList(yb1.m12566V(bt4Var2, 10));
                Iterator it = bt4Var2.f3228i.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((at4) it.next()).f1636a);
                }
                Locale[] localeArr = (Locale[]) arrayList3.toArray(new Locale[0]);
                c0510nq.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
            }
        }
        if (str2 != null && !str2.equals("")) {
            c0510nq.setFontFeatureSettings(str2);
        }
        if (ew8Var != null && !ew8Var.equals(ew8.f8505c)) {
            c0510nq.setTextScaleX(c0510nq.getTextScaleX() * ew8Var.f8506a);
            c0510nq.setTextSkewX(c0510nq.getTextSkewX() + ew8Var.f8507b);
        }
        c0510nq.m7684d(dw8Var.mo2154b());
        c0510nq.m7683c(dw8Var.mo2155c(), 9205357640488583168L, dw8Var.mo2153a());
        c0510nq.m7686f(ff8Var5.f9329n);
        c0510nq.m7687g(ff8Var5.f9328m);
        c0510nq.m7685e(ff8Var5.f9331p);
        if (sx8.m9962a(rx8.m9445b(j5), 4294967296L) && rx8.m9446c(j5) != 0.0f) {
            float textScaleX = c0510nq.getTextScaleX() * c0510nq.getTextSize();
            float fMo851S0 = e42Var.mo851S0(j5);
            if (textScaleX != 0.0f) {
                c0510nq.setLetterSpacing(fMo851S0 / textScaleX);
            }
        } else if (sx8.m9962a(rx8.m9445b(j5), 8589934592L)) {
            c0510nq.setLetterSpacing(rx8.m9446c(j5));
        }
        long j6 = ff8Var5.f9327l;
        kv0 kv0Var = ff8Var5.f9324i;
        boolean z8 = z7 && sx8.m9962a(rx8.m9445b(j5), 4294967296L) && rx8.m9446c(j5) != 0.0f;
        long j7 = bc1.f2455i;
        boolean z9 = (ua9.m10669a(j6, j7) || ua9.m10669a(j6, bc1.f2454h)) ? false : true;
        boolean z10 = (kv0Var == null || Float.compare(kv0Var.f18612a, 0.0f) == 0) ? false : true;
        ff8 ff8Var6 = (z8 || z9 || z10) ? new ff8(0L, 0L, null, null, null, null, null, z8 ? j5 : rx8.f31290c, z10 ? kv0Var : null, null, null, z9 ? j6 : j7, null, null, 63103) : null;
        List list3 = this.f38945k;
        if (ff8Var6 != null) {
            int size9 = list3.size() + 1;
            ArrayList arrayList4 = new ArrayList(size9);
            int i30 = 0;
            while (i30 < size9) {
                arrayList4.add(i30 == 0 ? new C0662rt(0, this.f38943i.length(), ff8Var6) : (C0662rt) this.f38945k.get(i30 - 1));
                i30++;
            }
            list3 = arrayList4;
        }
        String str3 = this.f38943i;
        float textSize = this.f38949o.getTextSize();
        lx8 lx8Var2 = this.f38944j;
        List list4 = this.f38946l;
        e42 e42Var5 = this.f38948n;
        boolean z11 = this.f38953s;
        String str4 = this.f38943i;
        if (this.f38955u == -1) {
            this.f38955u = (str4.length() > 512 || nl8.m7642d0(str4, '\n')) ? 1 : 0;
        }
        C0729tm c0729tm = AbstractC0766um.f35871a;
        if (z11 && vm2.m11069d()) {
            j56 j56Var2 = lx8Var2.f20535c;
            jn2 jn2Var = (j56Var2 == null || (t46Var2 = j56Var2.f15736b) == null) ? null : new jn2(t46Var2.f33352b);
            CharSequence charSequenceM11074g = vm2.m11068a().m11074g(0, str3.length(), (jn2Var == null || jn2Var.f16470a != 2) ? 0 : 1, str3);
            charSequenceM11074g.getClass();
            charSequence = charSequenceM11074g;
        } else {
            charSequence = str3;
        }
        if (list3.isEmpty() && list4.isEmpty() && z14.m12812k(lx8Var2.f20534b.f41019d, hw8.f13418c)) {
            charSequence2 = charSequence;
            if ((lx8Var2.f20534b.f41018c & 1095216660480L) != 0) {
                if (charSequence instanceof Spannable) {
                    spannableString = (Spannable) charSequence;
                } else {
                    spannableString = new SpannableString(charSequence);
                }
                ff8Var = lx8Var2.f20533a;
                xx5Var = lx8Var2.f20534b;
                if (z14.m12812k(ff8Var.f9328m, ms8.f22728c)) {
                    spannableString.setSpan(AbstractC0766um.f35871a, 0, str3.length(), 33);
                }
                j56Var = lx8Var2.f20535c;
                if (j56Var != null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z2) {
                    lo4Var = xx5Var.f41021f;
                    if (lo4Var == null) {
                    }
                    fM2011R = cp4.m2011R(xx5Var.f41018c, textSize, e42Var5);
                    if (Float.isNaN(fM2011R)) {
                        i2 = 0;
                    } else {
                        if (spannableString.length() != 0) {
                            length = spannableString.length() + 1;
                        } else {
                            length = spannableString.length() + 1;
                        }
                        int i31 = length;
                        i = lo4Var.f20134b;
                        if ((i & 1) > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i & 16) > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i2 = 0;
                        spannableString.setSpan(new mo4(fM2011R, i31, z3, z4, lo4Var.f20133a, lo4Var.f20135c), 0, spannableString.length(), 33);
                    }
                } else {
                    lo4Var = xx5Var.f41021f;
                    if (lo4Var == null) {
                    }
                    fM2011R = cp4.m2011R(xx5Var.f41018c, textSize, e42Var5);
                    if (Float.isNaN(fM2011R)) {
                        if (spannableString.length() != 0) {
                            length = spannableString.length() + 1;
                        } else {
                            length = spannableString.length() + 1;
                        }
                        int i32 = length;
                        i = lo4Var.f20134b;
                        if ((i & 1) > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i & 16) > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i2 = 0;
                        spannableString.setSpan(new mo4(fM2011R, i32, z3, z4, lo4Var.f20133a, lo4Var.f20135c), 0, spannableString.length(), 33);
                    } else {
                        i2 = 0;
                    }
                }
                hw8Var = xx5Var.f41019d;
                if (hw8Var != null) {
                    j2 = hw8Var.f13419a;
                    j3 = hw8Var.f13420b;
                    i24 = i2;
                    if (!rx8.m9444a(j2, qu4.m8959o(i24))) {
                        jM9445b = rx8.m9445b(j2);
                        if (sx8.m9962a(jM9445b, 4294967296L)) {
                            e42Var2 = e42Var5;
                            f = textSize;
                            fM9446c = e42Var2.mo851S0(j2);
                        } else {
                            f = textSize;
                            e42Var2 = e42Var5;
                            if (sx8.m9962a(jM9445b, 8589934592L)) {
                                fM9446c = rx8.m9446c(j2) * f;
                            } else {
                                fM9446c = 0.0f;
                            }
                        }
                        jM9445b2 = rx8.m9445b(j3);
                        if (sx8.m9962a(jM9445b2, 4294967296L)) {
                            fM9446c2 = e42Var2.mo851S0(j3);
                        } else if (sx8.m9962a(jM9445b2, 8589934592L)) {
                            fM9446c2 = rx8.m9446c(j3) * f;
                        } else {
                            fM9446c2 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fM9446c), (int) Math.ceil(fM9446c2)), 0, spannableString.length(), 33);
                    } else {
                        jM9445b = rx8.m9445b(j2);
                        if (sx8.m9962a(jM9445b, 4294967296L)) {
                            e42Var2 = e42Var5;
                            f = textSize;
                            fM9446c = e42Var2.mo851S0(j2);
                        } else {
                            f = textSize;
                            e42Var2 = e42Var5;
                            if (sx8.m9962a(jM9445b, 8589934592L)) {
                                fM9446c = rx8.m9446c(j2) * f;
                            } else {
                                fM9446c = 0.0f;
                            }
                        }
                        jM9445b2 = rx8.m9445b(j3);
                        if (sx8.m9962a(jM9445b2, 4294967296L)) {
                            fM9446c2 = e42Var2.mo851S0(j3);
                        } else if (sx8.m9962a(jM9445b2, 8589934592L)) {
                            fM9446c2 = rx8.m9446c(j3) * f;
                        } else {
                            fM9446c2 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fM9446c), (int) Math.ceil(fM9446c2)), 0, spannableString.length(), 33);
                    }
                } else {
                    e42Var2 = e42Var5;
                }
                arrayList = new ArrayList(list3.size());
                size = list3.size();
                for (i3 = 0; i3 < size; i3++) {
                    c0662rt4 = (C0662rt) list3.get(i3);
                    obj3 = c0662rt4.f31100a;
                    if (obj3 instanceof ff8) {
                        ff8Var4 = (ff8) obj3;
                        if (ff8Var4.f9321f == null) {
                            arrayList.add(c0662rt4);
                        } else {
                            arrayList.add(c0662rt4);
                        }
                    }
                }
                k03Var = ff8Var.f9321f;
                if (k03Var != null) {
                    ff8Var2 = new ff8(0L, 0L, ff8Var.f9318c, ff8Var.f9319d, ff8Var.f9320e, k03Var, null, 0L, null, null, null, 0L, null, null, 65475);
                } else {
                    ff8Var2 = new ff8(0L, 0L, ff8Var.f9318c, ff8Var.f9319d, ff8Var.f9320e, k03Var, null, 0L, null, null, null, 0L, null, null, 65475);
                }
                t87Var = new t87(spannableString, c0803vm, (byte) 5);
                if (arrayList.size() > 1) {
                    size2 = arrayList.size();
                    i4 = size2 << 1;
                    iArr = new int[i4];
                    size3 = arrayList.size();
                    for (i5 = 0; i5 < size3; i5++) {
                        C0662rt c0662rt5 = (C0662rt) arrayList.get(i5);
                        iArr[i5] = c0662rt5.f31101b;
                        iArr[i5 + size2] = c0662rt5.f31102c;
                    }
                    if (i4 > 1) {
                        Arrays.sort(iArr);
                    }
                    if (i4 == 0) {
                        px7.m8571h("Array is empty.");
                        throw null;
                    }
                    i6 = iArr[0];
                    i7 = 0;
                    while (i7 < i4) {
                        i8 = iArr[i7];
                        if (i8 == i6) {
                            arrayList2 = arrayList;
                            ff8Var3 = ff8Var2;
                            i10 = i4;
                        } else {
                            size4 = arrayList.size();
                            ff8VarM3499c = ff8Var2;
                            i9 = 0;
                            while (i9 < size4) {
                                ArrayList arrayList5 = arrayList;
                                C0662rt c0662rt6 = (C0662rt) arrayList.get(i9);
                                ff8 ff8Var7 = ff8Var2;
                                i11 = c0662rt6.f31101b;
                                int i33 = i4;
                                i12 = c0662rt6.f31102c;
                                if (i11 == i12) {
                                }
                                i9++;
                                arrayList = arrayList5;
                                ff8Var2 = ff8Var7;
                                i4 = i33;
                            }
                            arrayList2 = arrayList;
                            ff8Var3 = ff8Var2;
                            i10 = i4;
                            if (ff8VarM3499c != null) {
                                t87Var.mo25g(ff8VarM3499c, Integer.valueOf(i6), Integer.valueOf(i8));
                            }
                            i6 = i8;
                        }
                        i7++;
                        arrayList = arrayList2;
                        ff8Var2 = ff8Var3;
                        i4 = i10;
                    }
                } else if (!arrayList.isEmpty()) {
                    ff8 ff8Var8 = (ff8) ((C0662rt) arrayList.get(0)).f31100a;
                    t87Var.mo25g(ff8Var2 != null ? ff8Var2.m3499c(ff8Var8) : ff8Var8, Integer.valueOf(((C0662rt) arrayList.get(0)).f31101b), Integer.valueOf(((C0662rt) arrayList.get(0)).f31102c));
                }
                size5 = list3.size();
                i13 = 0;
                z5 = false;
                while (i13 < size5) {
                    c0662rt3 = (C0662rt) list3.get(i13);
                    obj2 = c0662rt3.f31100a;
                    if (obj2 instanceof ff8) {
                        i22 = c0662rt3.f31101b;
                        int i34 = c0662rt3.f31102c;
                        if (i22 >= 0) {
                            i20 = size5;
                            i21 = i13;
                            z5 = z5;
                            e42Var4 = e42Var2;
                            z5 = z5;
                        } else {
                            i20 = size5;
                            i21 = i13;
                            z5 = z5;
                            e42Var4 = e42Var2;
                            z5 = z5;
                        }
                    } else {
                        i20 = size5;
                        i21 = i13;
                        z5 = z5;
                        e42Var4 = e42Var2;
                        z5 = z5;
                    }
                    i13 = i21 + 1;
                    size5 = i20;
                    e42Var2 = e42Var4;
                }
                e42Var3 = e42Var2;
                if (z5) {
                    size7 = list3.size();
                    i16 = 0;
                    while (i16 < size7) {
                        c0662rt2 = (C0662rt) list3.get(i16);
                        interfaceC0550ot = (InterfaceC0550ot) c0662rt2.f31100a;
                        if (interfaceC0550ot instanceof ff8) {
                            i19 = c0662rt2.f31101b;
                            int i35 = c0662rt2.f31102c;
                            if (i19 >= 0) {
                                i17 = size7;
                                i18 = i16;
                            } else {
                                i17 = size7;
                                i18 = i16;
                            }
                        } else {
                            i17 = size7;
                            i18 = i16;
                        }
                        size7 = i17;
                        i16 = i18 + 1;
                    }
                }
                hw8Var2 = xx5Var.f41019d;
                if (hw8Var2 != null) {
                    j = hw8Var2.f13419a;
                    if (sx8.m9962a(rx8.m9445b(j), 4294967296L)) {
                        e42Var3.mo851S0(j);
                    }
                }
                size6 = list3.size();
                for (i14 = 0; i14 < size6; i14++) {
                    Object obj6 = ((C0662rt) list3.get(i14)).f31100a;
                }
                charSequence2 = spannableString;
                if (list4.size() > 0) {
                    c0662rt = (C0662rt) list4.get(0);
                    if (c0662rt.f31100a != null) {
                        px7.m8567c();
                        throw null;
                    }
                    for (Object obj7 : spannableString.getSpans(c0662rt.f31101b, c0662rt.f31102c, z99.class)) {
                        spannableString.removeSpan((z99) obj7);
                    }
                    throw null;
                }
            }
        } else {
            if (charSequence instanceof Spannable) {
                spannableString = (Spannable) charSequence;
            } else {
                spannableString = new SpannableString(charSequence);
            }
            ff8Var = lx8Var2.f20533a;
            xx5Var = lx8Var2.f20534b;
            if (z14.m12812k(ff8Var.f9328m, ms8.f22728c)) {
                spannableString.setSpan(AbstractC0766um.f35871a, 0, str3.length(), 33);
            }
            j56Var = lx8Var2.f20535c;
            if (j56Var != null || (t46Var = j56Var.f15736b) == null) {
                z2 = false;
            } else {
                z2 = t46Var.f33351a;
            }
            if (z2 || xx5Var.f41021f != null) {
                lo4Var = xx5Var.f41021f;
                lo4Var = lo4Var == null ? lo4.f20132d : lo4Var;
                fM2011R = cp4.m2011R(xx5Var.f41018c, textSize, e42Var5);
                if (Float.isNaN(fM2011R)) {
                    if (spannableString.length() != 0 || nl8.m7655q0(spannableString) == '\n') {
                        length = spannableString.length() + 1;
                    } else {
                        length = spannableString.length();
                    }
                    int i36 = length;
                    i = lo4Var.f20134b;
                    if ((i & 1) > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((i & 16) > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    i2 = 0;
                    spannableString.setSpan(new mo4(fM2011R, i36, z3, z4, lo4Var.f20133a, lo4Var.f20135c), 0, spannableString.length(), 33);
                }
                hw8Var = xx5Var.f41019d;
                if (hw8Var != null) {
                    j2 = hw8Var.f13419a;
                    j3 = hw8Var.f13420b;
                    i24 = i2;
                    if ((!rx8.m9444a(j2, qu4.m8959o(i24)) && rx8.m9444a(j3, qu4.m8959o(i24))) || (j2 & 1095216660480L) == r13 || (j3 & 1095216660480L) == 0) {
                        e42Var2 = e42Var5;
                    } else {
                        jM9445b = rx8.m9445b(j2);
                        if (sx8.m9962a(jM9445b, 4294967296L)) {
                            e42Var2 = e42Var5;
                            f = textSize;
                            fM9446c = e42Var2.mo851S0(j2);
                        } else {
                            f = textSize;
                            e42Var2 = e42Var5;
                            if (sx8.m9962a(jM9445b, 8589934592L)) {
                                fM9446c = rx8.m9446c(j2) * f;
                            } else {
                                fM9446c = 0.0f;
                            }
                        }
                        jM9445b2 = rx8.m9445b(j3);
                        if (sx8.m9962a(jM9445b2, 4294967296L)) {
                            fM9446c2 = e42Var2.mo851S0(j3);
                        } else if (sx8.m9962a(jM9445b2, 8589934592L)) {
                            fM9446c2 = rx8.m9446c(j3) * f;
                        } else {
                            fM9446c2 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fM9446c), (int) Math.ceil(fM9446c2)), 0, spannableString.length(), 33);
                    }
                } else {
                    e42Var2 = e42Var5;
                }
                arrayList = new ArrayList(list3.size());
                size = list3.size();
                while (i3 < size) {
                    c0662rt4 = (C0662rt) list3.get(i3);
                    obj3 = c0662rt4.f31100a;
                    if (obj3 instanceof ff8) {
                        ff8Var4 = (ff8) obj3;
                        if (ff8Var4.f9321f == null || ff8Var4.f9319d != null || ff8Var4.f9318c != null || ((ff8) obj3).f9320e != null) {
                            arrayList.add(c0662rt4);
                        }
                    }
                }
                k03Var = ff8Var.f9321f;
                if (k03Var != null && ff8Var.f9319d == null && ff8Var.f9318c == null && ff8Var.f9320e == null) {
                    ff8Var2 = null;
                } else {
                    ff8Var2 = new ff8(0L, 0L, ff8Var.f9318c, ff8Var.f9319d, ff8Var.f9320e, k03Var, null, 0L, null, null, null, 0L, null, null, 65475);
                }
                t87Var = new t87(spannableString, c0803vm, (byte) 5);
                if (arrayList.size() > 1) {
                    size2 = arrayList.size();
                    i4 = size2 << 1;
                    iArr = new int[i4];
                    size3 = arrayList.size();
                    while (i5 < size3) {
                        C0662rt c0662rt7 = (C0662rt) arrayList.get(i5);
                        iArr[i5] = c0662rt7.f31101b;
                        iArr[i5 + size2] = c0662rt7.f31102c;
                    }
                    if (i4 > 1) {
                        Arrays.sort(iArr);
                    }
                    if (i4 == 0) {
                        px7.m8571h("Array is empty.");
                        throw null;
                    }
                    i6 = iArr[0];
                    i7 = 0;
                    while (i7 < i4) {
                        i8 = iArr[i7];
                        if (i8 == i6) {
                            arrayList2 = arrayList;
                            ff8Var3 = ff8Var2;
                            i10 = i4;
                        } else {
                            size4 = arrayList.size();
                            ff8VarM3499c = ff8Var2;
                            i9 = 0;
                            while (i9 < size4) {
                                ArrayList arrayList6 = arrayList;
                                C0662rt c0662rt8 = (C0662rt) arrayList.get(i9);
                                ff8 ff8Var9 = ff8Var2;
                                i11 = c0662rt8.f31101b;
                                int i37 = i4;
                                i12 = c0662rt8.f31102c;
                                if (i11 == i12 && AbstractC0736tt.m10365b(i6, i8, i11, i12)) {
                                    ff8 ff8Var10 = (ff8) c0662rt8.f31100a;
                                    ff8VarM3499c = ff8VarM3499c == null ? ff8Var10 : ff8VarM3499c.m3499c(ff8Var10);
                                }
                                i9++;
                                arrayList = arrayList6;
                                ff8Var2 = ff8Var9;
                                i4 = i37;
                            }
                            arrayList2 = arrayList;
                            ff8Var3 = ff8Var2;
                            i10 = i4;
                            if (ff8VarM3499c != null) {
                                t87Var.mo25g(ff8VarM3499c, Integer.valueOf(i6), Integer.valueOf(i8));
                            }
                            i6 = i8;
                        }
                        i7++;
                        arrayList = arrayList2;
                        ff8Var2 = ff8Var3;
                        i4 = i10;
                    }
                } else if (!arrayList.isEmpty()) {
                    ff8 ff8Var11 = (ff8) ((C0662rt) arrayList.get(0)).f31100a;
                    t87Var.mo25g(ff8Var2 != null ? ff8Var2.m3499c(ff8Var11) : ff8Var11, Integer.valueOf(((C0662rt) arrayList.get(0)).f31101b), Integer.valueOf(((C0662rt) arrayList.get(0)).f31102c));
                }
                size5 = list3.size();
                i13 = 0;
                z5 = false;
                while (i13 < size5) {
                    c0662rt3 = (C0662rt) list3.get(i13);
                    obj2 = c0662rt3.f31100a;
                    if (obj2 instanceof ff8) {
                        i22 = c0662rt3.f31101b;
                        int i38 = c0662rt3.f31102c;
                        if (i22 >= 0 || i22 >= spannableString.length() || i38 <= i22 || i38 > spannableString.length()) {
                            i20 = size5;
                            i21 = i13;
                            z5 = z5;
                            e42Var4 = e42Var2;
                        } else {
                            ff8 ff8Var12 = (ff8) obj2;
                            i20 = size5;
                            i21 = i13;
                            long j8 = ff8Var12.f9323h;
                            kv0 kv0Var2 = ff8Var12.f9324i;
                            dw8 dw8Var2 = ff8Var12.f9316a;
                            if (kv0Var2 != null) {
                                spannableString.setSpan(new lv0(kv0Var2.f18612a, (byte) 0), i22, i38, 33);
                            }
                            cp4.m2012S(spannableString, dw8Var2.mo2154b(), i22, i38);
                            o01 o01VarMo2155c = dw8Var2.mo2155c();
                            float fMo2153a = dw8Var2.mo2153a();
                            if (o01VarMo2155c != null) {
                                if (o01VarMo2155c instanceof te8) {
                                    cp4.m2012S(spannableString, ((te8) o01VarMo2155c).f33868a, i22, i38);
                                } else {
                                    spannableString.setSpan(new e78((d78) o01VarMo2155c, fMo2153a), i22, i38, 33);
                                }
                            }
                            ms8 ms8Var = ff8Var12.f9328m;
                            if (ms8Var != null) {
                                int i39 = ms8Var.f22730a;
                                ns8 ns8Var = new ns8((i39 | 1) == i39, (i39 | 2) == i39);
                                i23 = 33;
                                spannableString.setSpan(ns8Var, i22, i38, 33);
                            } else {
                                i23 = 33;
                            }
                            e42Var4 = e42Var2;
                            cp4.m2013T(spannableString, ff8Var12.f9317b, e42Var4, i22, i38);
                            String str5 = ff8Var12.f9322g;
                            if (str5 != null) {
                                spannableString.setSpan(new p03(str5, (byte) 0), i22, i38, i23);
                            }
                            ew8 ew8Var2 = ff8Var12.f9325j;
                            if (ew8Var2 != null) {
                                spannableString.setSpan(new ScaleXSpan(ew8Var2.f8506a), i22, i38, i23);
                                spannableString.setSpan(new lv0(ew8Var2.f8507b, (byte) 1), i22, i38, i23);
                            }
                            cp4.m2014U(spannableString, ff8Var12.f9326k, i22, i38);
                            long j9 = ff8Var12.f9327l;
                            if (j9 != 16) {
                                spannableString.setSpan(new BackgroundColorSpan(jo7.m5793P(j9)), i22, i38, i23);
                            }
                            g78 g78Var = ff8Var12.f9329n;
                            if (g78Var != null) {
                                long j10 = g78Var.f10683b;
                                int iM5793P = jo7.m5793P(g78Var.f10682a);
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
                                float f2 = g78Var.f10684c;
                                j78 j78Var = new j78(iM5793P, fIntBitsToFloat, fIntBitsToFloat2, f2 == 0.0f ? Float.MIN_VALUE : f2);
                                i23 = 33;
                                spannableString.setSpan(j78Var, i22, i38, 33);
                            }
                            nd2 nd2Var = ff8Var12.f9331p;
                            if (nd2Var != null) {
                                spannableString.setSpan(new od2(nd2Var), i22, i38, i23);
                            }
                            z5 = (sx8.m9962a(rx8.m9445b(j8), 4294967296L) || sx8.m9962a(rx8.m9445b(j8), 8589934592L)) ? true : z5;
                        }
                        z5 = z5;
                    } else {
                        i20 = size5;
                        i21 = i13;
                        z5 = z5;
                        e42Var4 = e42Var2;
                        z5 = z5;
                    }
                    i13 = i21 + 1;
                    size5 = i20;
                    e42Var2 = e42Var4;
                }
                e42Var3 = e42Var2;
                if (z5) {
                    size7 = list3.size();
                    i16 = 0;
                    while (i16 < size7) {
                        c0662rt2 = (C0662rt) list3.get(i16);
                        interfaceC0550ot = (InterfaceC0550ot) c0662rt2.f31100a;
                        if (interfaceC0550ot instanceof ff8) {
                            i19 = c0662rt2.f31101b;
                            int i310 = c0662rt2.f31102c;
                            if (i19 >= 0 || i19 >= spannableString.length() || i310 <= i19 || i310 > spannableString.length()) {
                                i17 = size7;
                                i18 = i16;
                            } else {
                                long j11 = ((ff8) interfaceC0550ot).f9323h;
                                long jM9445b4 = rx8.m9445b(j11);
                                i17 = size7;
                                i18 = i16;
                                Object xj4Var = sx8.m9962a(jM9445b4, 4294967296L) ? new xj4(e42Var3.mo851S0(j11)) : sx8.m9962a(jM9445b4, 8589934592L) ? new wj4(rx8.m9446c(j11)) : null;
                                if (xj4Var != null) {
                                    spannableString.setSpan(xj4Var, i19, i310, 33);
                                }
                            }
                        } else {
                            i17 = size7;
                            i18 = i16;
                        }
                        size7 = i17;
                        i16 = i18 + 1;
                    }
                }
                hw8Var2 = xx5Var.f41019d;
                if (hw8Var2 != null) {
                    j = hw8Var2.f13419a;
                    if (sx8.m9962a(rx8.m9445b(j), 4294967296L)) {
                        e42Var3.mo851S0(j);
                    }
                }
                size6 = list3.size();
                while (i14 < size6) {
                    Object obj8 = ((C0662rt) list3.get(i14)).f31100a;
                }
                charSequence2 = spannableString;
                if (list4.size() > 0) {
                    c0662rt = (C0662rt) list4.get(0);
                    if (c0662rt.f31100a != null) {
                        px7.m8567c();
                        throw null;
                    }
                    while (i15 < r1) {
                        spannableString.removeSpan((z99) obj7);
                    }
                    throw null;
                }
            } else {
                float fM2011R2 = cp4.m2011R(xx5Var.f41018c, textSize, e42Var5);
                if (!Float.isNaN(fM2011R2)) {
                    spannableString.setSpan(new ho4(fM2011R2), 0, spannableString.length(), 33);
                }
            }
            i2 = 0;
            hw8Var = xx5Var.f41019d;
            if (hw8Var != null) {
                j2 = hw8Var.f13419a;
                j3 = hw8Var.f13420b;
                i24 = i2;
                if (!rx8.m9444a(j2, qu4.m8959o(i24))) {
                    jM9445b = rx8.m9445b(j2);
                    if (sx8.m9962a(jM9445b, 4294967296L)) {
                        e42Var2 = e42Var5;
                        f = textSize;
                        fM9446c = e42Var2.mo851S0(j2);
                    } else {
                        f = textSize;
                        e42Var2 = e42Var5;
                        if (sx8.m9962a(jM9445b, 8589934592L)) {
                            fM9446c = rx8.m9446c(j2) * f;
                        } else {
                            fM9446c = 0.0f;
                        }
                    }
                    jM9445b2 = rx8.m9445b(j3);
                    if (sx8.m9962a(jM9445b2, 4294967296L)) {
                        fM9446c2 = e42Var2.mo851S0(j3);
                    } else if (sx8.m9962a(jM9445b2, 8589934592L)) {
                        fM9446c2 = rx8.m9446c(j3) * f;
                    } else {
                        fM9446c2 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fM9446c), (int) Math.ceil(fM9446c2)), 0, spannableString.length(), 33);
                } else {
                    jM9445b = rx8.m9445b(j2);
                    if (sx8.m9962a(jM9445b, 4294967296L)) {
                        e42Var2 = e42Var5;
                        f = textSize;
                        fM9446c = e42Var2.mo851S0(j2);
                    } else {
                        f = textSize;
                        e42Var2 = e42Var5;
                        if (sx8.m9962a(jM9445b, 8589934592L)) {
                            fM9446c = rx8.m9446c(j2) * f;
                        } else {
                            fM9446c = 0.0f;
                        }
                    }
                    jM9445b2 = rx8.m9445b(j3);
                    if (sx8.m9962a(jM9445b2, 4294967296L)) {
                        fM9446c2 = e42Var2.mo851S0(j3);
                    } else if (sx8.m9962a(jM9445b2, 8589934592L)) {
                        fM9446c2 = rx8.m9446c(j3) * f;
                    } else {
                        fM9446c2 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fM9446c), (int) Math.ceil(fM9446c2)), 0, spannableString.length(), 33);
                }
            } else {
                e42Var2 = e42Var5;
            }
            arrayList = new ArrayList(list3.size());
            size = list3.size();
            while (i3 < size) {
                c0662rt4 = (C0662rt) list3.get(i3);
                obj3 = c0662rt4.f31100a;
                if (obj3 instanceof ff8) {
                    ff8Var4 = (ff8) obj3;
                    if (ff8Var4.f9321f == null) {
                        arrayList.add(c0662rt4);
                    } else {
                        arrayList.add(c0662rt4);
                    }
                }
            }
            k03Var = ff8Var.f9321f;
            if (k03Var != null) {
                ff8Var2 = new ff8(0L, 0L, ff8Var.f9318c, ff8Var.f9319d, ff8Var.f9320e, k03Var, null, 0L, null, null, null, 0L, null, null, 65475);
            } else {
                ff8Var2 = new ff8(0L, 0L, ff8Var.f9318c, ff8Var.f9319d, ff8Var.f9320e, k03Var, null, 0L, null, null, null, 0L, null, null, 65475);
            }
            t87Var = new t87(spannableString, c0803vm, (byte) 5);
            if (arrayList.size() > 1) {
                size2 = arrayList.size();
                i4 = size2 << 1;
                iArr = new int[i4];
                size3 = arrayList.size();
                while (i5 < size3) {
                    C0662rt c0662rt9 = (C0662rt) arrayList.get(i5);
                    iArr[i5] = c0662rt9.f31101b;
                    iArr[i5 + size2] = c0662rt9.f31102c;
                }
                if (i4 > 1) {
                    Arrays.sort(iArr);
                }
                if (i4 == 0) {
                    px7.m8571h("Array is empty.");
                    throw null;
                }
                i6 = iArr[0];
                i7 = 0;
                while (i7 < i4) {
                    i8 = iArr[i7];
                    if (i8 == i6) {
                        arrayList2 = arrayList;
                        ff8Var3 = ff8Var2;
                        i10 = i4;
                    } else {
                        size4 = arrayList.size();
                        ff8VarM3499c = ff8Var2;
                        i9 = 0;
                        while (i9 < size4) {
                            ArrayList arrayList7 = arrayList;
                            C0662rt c0662rt10 = (C0662rt) arrayList.get(i9);
                            ff8 ff8Var13 = ff8Var2;
                            i11 = c0662rt10.f31101b;
                            int i311 = i4;
                            i12 = c0662rt10.f31102c;
                            if (i11 == i12) {
                            }
                            i9++;
                            arrayList = arrayList7;
                            ff8Var2 = ff8Var13;
                            i4 = i311;
                        }
                        arrayList2 = arrayList;
                        ff8Var3 = ff8Var2;
                        i10 = i4;
                        if (ff8VarM3499c != null) {
                            t87Var.mo25g(ff8VarM3499c, Integer.valueOf(i6), Integer.valueOf(i8));
                        }
                        i6 = i8;
                    }
                    i7++;
                    arrayList = arrayList2;
                    ff8Var2 = ff8Var3;
                    i4 = i10;
                }
            } else if (!arrayList.isEmpty()) {
                ff8 ff8Var14 = (ff8) ((C0662rt) arrayList.get(0)).f31100a;
                t87Var.mo25g(ff8Var2 != null ? ff8Var2.m3499c(ff8Var14) : ff8Var14, Integer.valueOf(((C0662rt) arrayList.get(0)).f31101b), Integer.valueOf(((C0662rt) arrayList.get(0)).f31102c));
            }
            size5 = list3.size();
            i13 = 0;
            z5 = false;
            while (i13 < size5) {
                c0662rt3 = (C0662rt) list3.get(i13);
                obj2 = c0662rt3.f31100a;
                if (obj2 instanceof ff8) {
                    i22 = c0662rt3.f31101b;
                    int i312 = c0662rt3.f31102c;
                    if (i22 >= 0) {
                        i20 = size5;
                        i21 = i13;
                        z5 = z5;
                        e42Var4 = e42Var2;
                        z5 = z5;
                    } else {
                        i20 = size5;
                        i21 = i13;
                        z5 = z5;
                        e42Var4 = e42Var2;
                        z5 = z5;
                    }
                } else {
                    i20 = size5;
                    i21 = i13;
                    z5 = z5;
                    e42Var4 = e42Var2;
                    z5 = z5;
                }
                i13 = i21 + 1;
                size5 = i20;
                e42Var2 = e42Var4;
            }
            e42Var3 = e42Var2;
            if (z5) {
                size7 = list3.size();
                i16 = 0;
                while (i16 < size7) {
                    c0662rt2 = (C0662rt) list3.get(i16);
                    interfaceC0550ot = (InterfaceC0550ot) c0662rt2.f31100a;
                    if (interfaceC0550ot instanceof ff8) {
                        i19 = c0662rt2.f31101b;
                        int i313 = c0662rt2.f31102c;
                        if (i19 >= 0) {
                            i17 = size7;
                            i18 = i16;
                        } else {
                            i17 = size7;
                            i18 = i16;
                        }
                    } else {
                        i17 = size7;
                        i18 = i16;
                    }
                    size7 = i17;
                    i16 = i18 + 1;
                }
            }
            hw8Var2 = xx5Var.f41019d;
            if (hw8Var2 != null) {
                j = hw8Var2.f13419a;
                if (sx8.m9962a(rx8.m9445b(j), 4294967296L)) {
                    e42Var3.mo851S0(j);
                }
            }
            size6 = list3.size();
            while (i14 < size6) {
                Object obj9 = ((C0662rt) list3.get(i14)).f31100a;
            }
            charSequence2 = spannableString;
            if (list4.size() > 0) {
                c0662rt = (C0662rt) list4.get(0);
                if (c0662rt.f31100a != null) {
                    px7.m8567c();
                    throw null;
                }
                while (i15 < r1) {
                    spannableString.removeSpan((z99) obj7);
                }
                throw null;
            }
        }
        this.f38950p = charSequence2;
        this.f38951q = new he4(charSequence2, this.f38949o, this.f38954t);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11587a() {
        j05 j05Var = this.f38952r;
        if (j05Var != null ? j05Var.m5415u() : false) {
            return true;
        }
        if (!this.f38953s && yy4.m12762p(this.f38944j)) {
            b0a b0aVar = ym2.f42058a;
            b0a b0aVar2 = ym2.f42058a;
            jg8 jg8VarM810q = (jg8) b0aVar2.f1944i;
            if (jg8VarM810q == null) {
                if (vm2.m11069d()) {
                    jg8VarM810q = b0aVar2.m810q();
                    b0aVar2.f1944i = jg8VarM810q;
                } else {
                    jg8VarM810q = dz0.f6923i;
                }
            }
            if (((Boolean) jg8VarM810q.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final float m11588b() {
        he4 he4Var = this.f38951q;
        float f = he4Var.f12613e;
        TextPaint textPaint = he4Var.f12610b;
        if (!Float.isNaN(f)) {
            return he4Var.f12613e;
        }
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = he4Var.f12609a;
        lineInstance.setText(new v81(charSequence, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, C0823w5.f38215j);
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new s04(i, next, 1));
            } else {
                s04 s04Var = (s04) priorityQueue.peek();
                if (s04Var != null && s04Var.f28186j - s04Var.f28185i < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new s04(i, next, 1));
                }
            }
            i = next;
        }
        float desiredWidth = 0.0f;
        if (!priorityQueue.isEmpty()) {
            Iterator it = priorityQueue.iterator();
            if (!it.hasNext()) {
                bf2.m1136e();
                return 0.0f;
            }
            s04 s04Var2 = (s04) it.next();
            desiredWidth = Layout.getDesiredWidth(he4Var.m4482b(), s04Var2.f28185i, s04Var2.f28186j, textPaint);
            while (it.hasNext()) {
                s04 s04Var3 = (s04) it.next();
                desiredWidth = Math.max(desiredWidth, Layout.getDesiredWidth(he4Var.m4482b(), s04Var3.f28185i, s04Var3.f28186j, textPaint));
            }
        }
        he4Var.f12613e = desiredWidth;
        return desiredWidth;
    }
}
