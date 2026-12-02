package p000;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class rj7 implements InputConnection {

    /* JADX INFO: renamed from: a */
    public final b0a f30648a;

    /* JADX INFO: renamed from: b */
    public final boolean f30649b;

    /* JADX INFO: renamed from: c */
    public final sj4 f30650c;

    /* JADX INFO: renamed from: d */
    public final yu8 f30651d;

    /* JADX INFO: renamed from: e */
    public final zj9 f30652e;

    /* JADX INFO: renamed from: f */
    public int f30653f;

    /* JADX INFO: renamed from: g */
    public bw8 f30654g;

    /* JADX INFO: renamed from: h */
    public int f30655h;

    /* JADX INFO: renamed from: i */
    public boolean f30656i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f30657j = new ArrayList();

    /* JADX INFO: renamed from: k */
    public boolean f30658k = true;

    public rj7(bw8 bw8Var, b0a b0aVar, boolean z, sj4 sj4Var, yu8 yu8Var, zj9 zj9Var) {
        this.f30648a = b0aVar;
        this.f30649b = z;
        this.f30650c = sj4Var;
        this.f30651d = yu8Var;
        this.f30652e = zj9Var;
        this.f30654g = bw8Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m9298a(ql2 ql2Var) {
        this.f30653f++;
        try {
            this.f30657j.add(ql2Var);
        } finally {
            m9299b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m9299b() {
        int i = this.f30653f - 1;
        this.f30653f = i;
        if (i == 0) {
            ArrayList arrayList = this.f30657j;
            if (!arrayList.isEmpty()) {
                ((tj4) this.f30648a.f1944i).f34051c.mo37c(new ArrayList(arrayList));
                arrayList.clear();
            }
        }
        return this.f30653f > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z = this.f30658k;
        if (!z) {
            return z;
        }
        this.f30653f++;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m9300c(int i) {
        sendKeyEvent(new KeyEvent(0, i));
        sendKeyEvent(new KeyEvent(1, i));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        boolean z = this.f30658k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f30657j.clear();
        this.f30653f = 0;
        this.f30658k = false;
        ArrayList arrayList = ((tj4) this.f30648a.f1944i).f34058j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (z14.m12812k(((WeakReference) arrayList.get(i)).get(), this)) {
                arrayList.remove(i);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z = this.f30658k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        boolean z = this.f30658k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z = this.f30658k;
        return z ? this.f30649b : z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        boolean z = this.f30658k;
        if (z) {
            m9298a(new pe1(i, String.valueOf(charSequence)));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        boolean z = this.f30658k;
        if (!z) {
            return z;
        }
        m9298a(new z32(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        boolean z = this.f30658k;
        if (!z) {
            return z;
        }
        m9298a(new a42(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return m9299b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z = this.f30658k;
        if (!z) {
            return z;
        }
        m9298a(new dv2());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        bw8 bw8Var = this.f30654g;
        return TextUtils.getCapsMode(bw8Var.f3361a.f32825j, dx8.m2614g(bw8Var.f3362b), i);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        boolean z = (i & 1) != 0;
        this.f30656i = z;
        if (z) {
            this.f30655h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return m15.m7037B(this.f30654g);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        if (dx8.m2611d(this.f30654g.f3362b)) {
            return null;
        }
        return f95.m3345m(this.f30654g).f32825j;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        return f95.m3347o(this.f30654g, i).f32825j;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        return f95.m3348p(this.f30654g, i).f32825j;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        boolean z = this.f30658k;
        if (z) {
            z = false;
            switch (i) {
                case R.id.selectAll:
                    m9298a(new n68(0, this.f30654g.f3361a.f32825j.length()));
                    break;
                case R.id.cut:
                    m9300c(277);
                    return false;
                case R.id.copy:
                    m9300c(278);
                    return false;
                case R.id.paste:
                    m9300c(279);
                    return false;
                default:
                    return false;
            }
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        int i2;
        boolean z = this.f30658k;
        if (z) {
            z = true;
            if (i != 0) {
                switch (i) {
                    case 2:
                        i2 = 2;
                        break;
                    case 3:
                        i2 = 3;
                        break;
                    case 4:
                        i2 = 4;
                        break;
                    case pv6.STRING_FIELD_NUMBER /* 5 */:
                        i2 = 6;
                        break;
                    case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                        i2 = 7;
                        break;
                    case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                        i2 = 5;
                        break;
                    default:
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i);
                        i2 = 1;
                        break;
                }
            } else {
                i2 = 1;
            }
            ((tj4) this.f30648a.f1944i).f34052d.mo37c(new tr3(i2));
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x0312 A[PHI: r6
  0x0312: PHI (r6v1 int) = 
  (r6v0 int)
  (r6v0 int)
  (r6v0 int)
  (r6v14 int)
  (r6v16 int)
  (r6v18 int)
  (r6v20 int)
  (r6v23 int)
  (r6v27 int)
  (r6v31 int)
  (r6v35 int)
  (r6v40 int)
 binds: [B:5:0x0017, B:7:0x001b, B:13:0x0030, B:108:0x025f, B:100:0x0222, B:89:0x01ce, B:84:0x01b8, B:70:0x0155, B:61:0x0131, B:49:0x00e7, B:34:0x00a3, B:22:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        byte b;
        C0699st c0699st;
        int i;
        int i2;
        String string;
        tw8 tw8VarM9871d;
        tw8 tw8VarM9871d2;
        if (Build.VERSION.SDK_INT >= 34) {
            j17 j17Var = new j17(this, (byte) 11);
            sj4 sj4Var = this.f30650c;
            int iM13040s = 3;
            if (sj4Var == null || (c0699st = sj4Var.f32456j) == null) {
                b = 0;
            } else {
                tw8 tw8VarM9871d3 = sj4Var.m9871d();
                if (c0699st.equals(tw8VarM9871d3 != null ? tw8VarM9871d3.f34799a.f32982a.f31251a : null)) {
                    boolean zM408q = AbstractC0023am.m408q(handwritingGesture);
                    yu8 yu8Var = this.f30651d;
                    if (zM408q) {
                        SelectGesture selectGestureM5668n = je3.m5668n(handwritingGesture);
                        long jM3793C = fy5.m3793C(sj4Var, v15.m10881M(selectGestureM5668n.getSelectionArea()), selectGestureM5668n.getGranularity() != 1 ? 0 : 1);
                        if (dx8.m2611d(jM3793C)) {
                            iM13040s = zl5.m13040s(je3.m5664j(selectGestureM5668n), j17Var);
                            b = 0;
                        } else {
                            j17Var.mo37c(new n68((int) (jM3793C >> 32), (int) (jM3793C & 4294967295L)));
                            if (yu8Var != null) {
                                yu8Var.m12725e(true);
                            }
                            b = 0;
                            iM13040s = 1;
                        }
                    } else if (je3.m5652B(handwritingGesture)) {
                        DeleteGesture deleteGestureM5663i = je3.m5663i(handwritingGesture);
                        int i3 = deleteGestureM5663i.getGranularity() != 1 ? 0 : 1;
                        long jM3793C2 = fy5.m3793C(sj4Var, v15.m10881M(deleteGestureM5663i.getDeletionArea()), i3);
                        if (dx8.m2611d(jM3793C2)) {
                            iM13040s = zl5.m13040s(je3.m5664j(deleteGestureM5663i), j17Var);
                            b = 0;
                        } else {
                            zl5.m13014N(jM3793C2, c0699st, i3 == 1, j17Var);
                            b = 0;
                            iM13040s = 1;
                        }
                    } else if (je3.m5653C(handwritingGesture)) {
                        SelectRangeGesture selectRangeGestureM5669o = je3.m5669o(handwritingGesture);
                        long jM3795E = fy5.m3795E(sj4Var, v15.m10881M(selectRangeGestureM5669o.getSelectionStartArea()), v15.m10881M(selectRangeGestureM5669o.getSelectionEndArea()), selectRangeGestureM5669o.getGranularity() != 1 ? 0 : 1);
                        if (dx8.m2611d(jM3795E)) {
                            iM13040s = zl5.m13040s(je3.m5664j(selectRangeGestureM5669o), j17Var);
                            b = 0;
                        } else {
                            j17Var.mo37c(new n68((int) (jM3795E >> 32), (int) (jM3795E & 4294967295L)));
                            if (yu8Var != null) {
                                yu8Var.m12725e(true);
                            }
                            b = 0;
                            iM13040s = 1;
                        }
                    } else if (je3.m5654D(handwritingGesture)) {
                        DeleteRangeGesture deleteRangeGestureM6201h = ke3.m6201h(handwritingGesture);
                        int i4 = deleteRangeGestureM6201h.getGranularity() != 1 ? 0 : 1;
                        long jM3795E2 = fy5.m3795E(sj4Var, v15.m10881M(deleteRangeGestureM6201h.getDeletionStartArea()), v15.m10881M(deleteRangeGestureM6201h.getDeletionEndArea()), i4);
                        if (dx8.m2611d(jM3795E2)) {
                            iM13040s = zl5.m13040s(je3.m5664j(deleteRangeGestureM6201h), j17Var);
                            b = 0;
                        } else {
                            zl5.m13014N(jM3795E2, c0699st, i4 == 1, j17Var);
                            b = 0;
                            iM13040s = 1;
                        }
                    } else {
                        boolean zM5651A = je3.m5651A(handwritingGesture);
                        zj9 zj9Var = this.f30652e;
                        if (zM5651A) {
                            JoinOrSplitGesture joinOrSplitGestureM5666l = je3.m5666l(handwritingGesture);
                            if (zj9Var == null) {
                                iM13040s = zl5.m13040s(je3.m5678x(joinOrSplitGestureM5666l), j17Var);
                            } else {
                                long jM3808R = fy5.m3808R(joinOrSplitGestureM5666l.getJoinOrSplitPoint());
                                tw8 tw8VarM9871d4 = sj4Var.m9871d();
                                int iM3791A = tw8VarM9871d4 != null ? fy5.m3791A(tw8VarM9871d4.f34799a.f32983b, jM3808R, sj4Var.m9870c(), zj9Var) : -1;
                                if (iM3791A == -1 || ((tw8VarM9871d2 = sj4Var.m9871d()) != null && fy5.m3800J(tw8VarM9871d2.f34799a, iM3791A))) {
                                    iM13040s = zl5.m13040s(je3.m5664j(joinOrSplitGestureM5666l), j17Var);
                                } else {
                                    long jM3804N = fy5.m3804N(c0699st, iM3791A);
                                    if (dx8.m2611d(jM3804N)) {
                                        int i5 = (int) (jM3804N >> 32);
                                        j17Var.mo37c(new le3(new ql2[]{new n68(i5, i5), new pe1(1, " ")}));
                                    } else {
                                        zl5.m13014N(jM3804N, c0699st, false, j17Var);
                                    }
                                    b = 0;
                                    iM13040s = 1;
                                }
                            }
                            b = 0;
                        } else {
                            if (je3.m5672r(handwritingGesture)) {
                                InsertGesture insertGestureM5665k = je3.m5665k(handwritingGesture);
                                if (zj9Var == null) {
                                    iM13040s = zl5.m13040s(je3.m5678x(insertGestureM5665k), j17Var);
                                } else {
                                    long jM3808R2 = fy5.m3808R(insertGestureM5665k.getInsertionPoint());
                                    tw8 tw8VarM9871d5 = sj4Var.m9871d();
                                    int iM3791A2 = tw8VarM9871d5 != null ? fy5.m3791A(tw8VarM9871d5.f34799a.f32983b, jM3808R2, sj4Var.m9870c(), zj9Var) : -1;
                                    if (iM3791A2 == -1 || ((tw8VarM9871d = sj4Var.m9871d()) != null && fy5.m3800J(tw8VarM9871d.f34799a, iM3791A2))) {
                                        iM13040s = zl5.m13040s(je3.m5664j(insertGestureM5665k), j17Var);
                                    } else {
                                        j17Var.mo37c(new le3(new ql2[]{new n68(iM3791A2, iM3791A2), new pe1(1, insertGestureM5665k.getTextToInsert())}));
                                        b = 0;
                                        iM13040s = 1;
                                    }
                                }
                            } else if (je3.m5679y(handwritingGesture)) {
                                RemoveSpaceGesture removeSpaceGestureM5667m = je3.m5667m(handwritingGesture);
                                tw8 tw8VarM9871d6 = sj4Var.m9871d();
                                long jM3792B = fy5.m3792B(tw8VarM9871d6 != null ? tw8VarM9871d6.f34799a : null, fy5.m3808R(removeSpaceGestureM5667m.getStartPoint()), fy5.m3808R(removeSpaceGestureM5667m.getEndPoint()), sj4Var.m9870c(), zj9Var);
                                if (dx8.m2611d(jM3792B)) {
                                    iM13040s = zl5.m13040s(je3.m5664j(removeSpaceGestureM5667m), j17Var);
                                } else {
                                    String strM8891G = qr4.m8891G(jM3792B, c0699st);
                                    Pattern patternCompile = Pattern.compile("\\s+");
                                    patternCompile.getClass();
                                    strM8891G.getClass();
                                    Matcher matcher = patternCompile.matcher(strM8891G);
                                    matcher.getClass();
                                    b15 b15VarM12276k = xo4.m12276k(matcher, 0, strM8891G);
                                    if (b15VarM12276k == null) {
                                        string = strM8891G.toString();
                                        b = 0;
                                        i2 = -1;
                                        i = -1;
                                    } else {
                                        int length = strM8891G.length();
                                        StringBuilder sb = new StringBuilder(length);
                                        int i6 = 0;
                                        b = 0;
                                        i = -1;
                                        while (true) {
                                            sb.append((CharSequence) strM8891G, i6, b15VarM12276k.m823b().f28185i);
                                            if (i == -1) {
                                                i = b15VarM12276k.m823b().f28185i;
                                            }
                                            i2 = b15VarM12276k.m823b().f28186j + 1;
                                            sb.append((CharSequence) "");
                                            i6 = b15VarM12276k.m823b().f28186j + 1;
                                            b15VarM12276k = b15VarM12276k.m824c();
                                            if (i6 >= length) {
                                                break;
                                            } else if (b15VarM12276k == null) {
                                                sb.append((CharSequence) strM8891G, i6, length);
                                                break;
                                            }
                                        }
                                        string = sb.toString();
                                    }
                                    if (i == -1 || i2 == -1) {
                                        iM13040s = zl5.m13040s(je3.m5664j(removeSpaceGestureM5667m), j17Var);
                                    } else {
                                        int i7 = (int) (jM3792B >> 32);
                                        String strSubstring = string.substring(i, string.length() - (dx8.m2612e(jM3792B) - i2));
                                        n68 n68Var = new n68(i7 + i, i7 + i2);
                                        pe1 pe1Var = new pe1(1, strSubstring);
                                        ql2[] ql2VarArr = new ql2[2];
                                        ql2VarArr[b] = n68Var;
                                        ql2VarArr[1] = pe1Var;
                                        j17Var.mo37c(new le3(ql2VarArr));
                                        iM13040s = 1;
                                    }
                                }
                            } else {
                                b = 0;
                                iM13040s = 2;
                            }
                            b = 0;
                        }
                    }
                } else {
                    b = 0;
                }
            }
            if (intConsumer != null) {
                if (executor != null) {
                    executor.execute(new RunnableC0293hu(intConsumer, iM13040s, b));
                } else {
                    intConsumer.accept(iM13040s);
                }
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z = this.f30658k;
        if (z) {
            return true;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        sj4 sj4Var;
        C0699st c0699st;
        if (Build.VERSION.SDK_INT >= 34 && (sj4Var = this.f30650c) != null && (c0699st = sj4Var.f32456j) != null) {
            tw8 tw8VarM9871d = sj4Var.m9871d();
            if (c0699st.equals(tw8VarM9871d != null ? tw8VarM9871d.f34799a.f32982a.f31251a : null)) {
                boolean zM408q = AbstractC0023am.m408q(previewableHandwritingGesture);
                byte b = 1;
                ee3 ee3Var = ee3.f7584i;
                yu8 yu8Var = this.f30651d;
                if (zM408q) {
                    SelectGesture selectGestureM5668n = je3.m5668n(previewableHandwritingGesture);
                    if (yu8Var != null) {
                        long jM3793C = fy5.m3793C(sj4Var, v15.m10881M(selectGestureM5668n.getSelectionArea()), selectGestureM5668n.getGranularity() != 1 ? 0 : 1);
                        sj4 sj4Var2 = yu8Var.f42384d;
                        if (sj4Var2 != null) {
                            sj4Var2.m9873f(jM3793C);
                        }
                        sj4 sj4Var3 = yu8Var.f42384d;
                        if (sj4Var3 != null) {
                            sj4Var3.m9872e(dx8.f6868b);
                        }
                        if (!dx8.m2611d(jM3793C)) {
                            yu8Var.m12741u(false);
                            yu8Var.m12738r(ee3Var);
                        }
                    }
                } else if (je3.m5652B(previewableHandwritingGesture)) {
                    DeleteGesture deleteGestureM5663i = je3.m5663i(previewableHandwritingGesture);
                    if (yu8Var != null) {
                        long jM3793C2 = fy5.m3793C(sj4Var, v15.m10881M(deleteGestureM5663i.getDeletionArea()), deleteGestureM5663i.getGranularity() != 1 ? 0 : 1);
                        sj4 sj4Var4 = yu8Var.f42384d;
                        if (sj4Var4 != null) {
                            sj4Var4.m9872e(jM3793C2);
                        }
                        sj4 sj4Var5 = yu8Var.f42384d;
                        if (sj4Var5 != null) {
                            sj4Var5.m9873f(dx8.f6868b);
                        }
                        if (!dx8.m2611d(jM3793C2)) {
                            yu8Var.m12741u(false);
                            yu8Var.m12738r(ee3Var);
                        }
                    }
                } else if (je3.m5653C(previewableHandwritingGesture)) {
                    SelectRangeGesture selectRangeGestureM5669o = je3.m5669o(previewableHandwritingGesture);
                    if (yu8Var != null) {
                        long jM3795E = fy5.m3795E(sj4Var, v15.m10881M(selectRangeGestureM5669o.getSelectionStartArea()), v15.m10881M(selectRangeGestureM5669o.getSelectionEndArea()), selectRangeGestureM5669o.getGranularity() != 1 ? 0 : 1);
                        sj4 sj4Var6 = yu8Var.f42384d;
                        if (sj4Var6 != null) {
                            sj4Var6.m9873f(jM3795E);
                        }
                        sj4 sj4Var7 = yu8Var.f42384d;
                        if (sj4Var7 != null) {
                            sj4Var7.m9872e(dx8.f6868b);
                        }
                        if (!dx8.m2611d(jM3795E)) {
                            yu8Var.m12741u(false);
                            yu8Var.m12738r(ee3Var);
                        }
                    }
                } else if (je3.m5654D(previewableHandwritingGesture)) {
                    DeleteRangeGesture deleteRangeGestureM6201h = ke3.m6201h(previewableHandwritingGesture);
                    if (yu8Var != null) {
                        long jM3795E2 = fy5.m3795E(sj4Var, v15.m10881M(deleteRangeGestureM6201h.getDeletionStartArea()), v15.m10881M(deleteRangeGestureM6201h.getDeletionEndArea()), deleteRangeGestureM6201h.getGranularity() != 1 ? 0 : 1);
                        sj4 sj4Var8 = yu8Var.f42384d;
                        if (sj4Var8 != null) {
                            sj4Var8.m9872e(jM3795E2);
                        }
                        sj4 sj4Var9 = yu8Var.f42384d;
                        if (sj4Var9 != null) {
                            sj4Var9.m9873f(dx8.f6868b);
                        }
                        if (!dx8.m2611d(jM3795E2)) {
                            yu8Var.m12741u(false);
                            yu8Var.m12738r(ee3Var);
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new ki1(yu8Var, b));
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0065 A[Catch: all -> 0x0072, TryCatch #0 {, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:49:0x006e), top: B:56:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:48:0x006b A[Catch: all -> 0x0072, TryCatch #0 {, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:49:0x006e), top: B:56:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:56:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        nj4 nj4Var;
        boolean z4 = this.f30658k;
        if (!z4) {
            return z4;
        }
        boolean z5 = false;
        boolean z6 = (i & 1) != 0;
        boolean z7 = (i & 2) != 0;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            z2 = (i & 16) != 0;
            z3 = (i & 8) != 0;
            boolean z8 = (i & 4) != 0;
            if (i2 >= 34 && (i & 32) != 0) {
                z5 = true;
            }
            if (z2 || z3 || z8 || z5) {
                z = z5;
                z5 = z8;
            } else {
                if (i2 >= 34) {
                    z = true;
                    z5 = true;
                } else {
                    z = z5;
                    z5 = true;
                }
                z2 = z5;
            }
            nj4Var = ((tj4) this.f30648a.f1944i).f34061m;
            synchronized (nj4Var.f23913c) {
                nj4Var.f23916f = z2;
                nj4Var.f23917g = z3;
                nj4Var.f23918h = z5;
                nj4Var.f23919i = z;
                if (z6) {
                    nj4Var.f23915e = true;
                    if (nj4Var.f23920j != null) {
                        nj4Var.m7590a();
                    }
                }
                nj4Var.f23914d = z7;
            }
            return true;
        }
        z = false;
        z2 = true;
        z3 = z2;
        nj4Var = ((tj4) this.f30648a.f1944i).f34061m;
        synchronized (nj4Var.f23913c) {
            nj4Var.f23916f = z2;
            nj4Var.f23917g = z3;
            nj4Var.f23918h = z5;
            nj4Var.f23919i = z;
            if (z6) {
                nj4Var.f23915e = true;
                if (nj4Var.f23920j != null) {
                    nj4Var.m7590a();
                }
            }
            nj4Var.f23914d = z7;
            return true;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z = this.f30658k;
        if (!z) {
            return z;
        }
        ((BaseInputConnection) ((tj4) this.f30648a.f1944i).f34059k.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        boolean z = this.f30658k;
        if (z) {
            m9298a(new f68(i, i2));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        boolean z = this.f30658k;
        if (z) {
            m9298a(new g68(i, String.valueOf(charSequence)));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        boolean z = this.f30658k;
        if (!z) {
            return z;
        }
        m9298a(new n68(i, i2));
        return true;
    }
}
