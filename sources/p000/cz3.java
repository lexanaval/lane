package p000;

import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class cz3 extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f5288a = 1;

    public /* synthetic */ cz3(InputConnection inputConnection, boolean z) {
        super(inputConnection, z);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        Bundle bundle2;
        switch (this.f5288a) {
            case 0:
                b0a b0aVar = inputContentInfo == null ? null : new b0a(new jl9((Object) inputContentInfo, (byte) 12));
                if ((i & 1) != 0) {
                    try {
                        ((InputContentInfo) ((jl9) b0aVar.f1944i).f16407j).requestPermission();
                        InputContentInfo inputContentInfo2 = (InputContentInfo) ((jl9) b0aVar.f1944i).f16407j;
                        bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
                        bundle2.putParcelable("EXTRA_INPUT_CONTENT_INFO", inputContentInfo2);
                    } catch (Exception e) {
                        e.toString();
                    }
                } else {
                    bundle2 = bundle;
                }
                jl9 jl9Var = (jl9) b0aVar.f1944i;
                jl9 jl9Var2 = (jl9) b0aVar.f1944i;
                ClipDescription description = ((InputContentInfo) jl9Var.f16407j).getDescription();
                InputContentInfo inputContentInfo3 = (InputContentInfo) jl9Var2.f16407j;
                new ClipData(description, new ClipData.Item(inputContentInfo3.getContentUri()));
                ((InputContentInfo) jl9Var2.f16407j).getDescription();
                inputContentInfo3.getLinkUri();
                if (bundle2 == null) {
                    Bundle bundle3 = Bundle.EMPTY;
                }
                return super.commitContent(inputContentInfo, i, bundle);
            default:
                return false;
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        switch (this.f5288a) {
            case 1:
                return true;
            default:
                return super.performPrivateCommand(str, bundle);
        }
    }

    public cz3(cz3 cz3Var, gm7 gm7Var) {
        super(cz3Var, false);
    }
}
