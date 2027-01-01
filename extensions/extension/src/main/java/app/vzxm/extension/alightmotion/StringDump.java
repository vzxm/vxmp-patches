package app.vzxm.extension.alightmotion;

import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

@SuppressWarnings("unused")
public final class StringDump {
    private static final String TAG = "VXMPDUMP";
    private static boolean done = false;

    private static final String[] HOLDERS = {
        "androidx.compose.ui.internal.sv.BdJTTwBIWMOsu",
        "com.google.android.gms.ads.mediation.rtb.spk.LsVmdjeWgSUNVK",
        "Lb.PoT.oerCgOYEvcHzGL",
        "fM.voZy.SwbTFybAKmOQP",
        "br0.GQSy.PXHahLwDCfJyb",
        "Jf.tNC.duCXcuCXs",
        "com.firebase.ui.auth.viewmodel.phone.Hq.xfnVCaOw",
        "com.bendingspoons.pico.domain.entities.Gf.yzOKgJGNPpgZVc",
        "androidx.media3.ui.compose.state.Qu.cwZze",
        "HD.BCHl.zjoBxogkij",
        "QU.oFv.BMMnstXv",
        "i1Y.dj.erLSvSdr",
        "androidx.media3.extractor.heif.XlY.pkLhFnEcwdA",
        "com.alightcreative.export.preview.uS.GCfhlZv",
        "mVu.NSR.JbxpttS",
        "zt4.LB.jtvmRTBfTBr",
        "com.fyber.inneractive.sdk.network.timeouts.gBQ.NIURHxy",
        "androidx.compose.ui.graphics.painter.xf.alpYoRUEdLtw",
        "XEa.Wc.vaJnILJ",
        "eD1.ZFi.NUFaTRK",
        "com.google.android.gms.ads.internal.overlay.Es.yjEAAVDBRQcEUU",
        "FOx.xPc.yvoXIFBKT",
        "vME.BbfJ.jfeEocZQrCzl",
        "eB.jv.nNuzGZMYMnI",
        "cPo.nTO.RLrknPVQHx",
        "wh.ijht.yuNOwRTu",
        "android.support.v4.media.session.vKr.RtRYFtvw",
        "com.google.firebase.perf.nV.khVabbowc",
        "androidx.compose.foundation.interaction.UDGB.lDRZX",
        "fG.sCWv.UaNAroQLqG",
        "androidx.browser.trusted.splashscreens.LpxQ.EbnhoIuGSaSyos",
        "com.bendingspoons.networking.wa.wHvrk"
    };

    public static synchronized void dump() {
        if (done) return;
        done = true;
        int fields = 0;
        int nulls = 0;
        for (String name : HOLDERS) {
            try {
                Class<?> holder = Class.forName(name);
                Log.i(TAG, "@" + name);
                for (Field field : holder.getDeclaredFields()) {
                    if (!Modifier.isStatic(field.getModifiers()) || field.getType() != String.class) continue;
                    field.setAccessible(true);
                    String value = (String) field.get(null);
                    if (value == null) {
                        nulls++;
                        Log.i(TAG, "!" + field.getName());
                    } else {
                        fields++;
                        Log.i(TAG, field.getName() + "\t" + escape(value));
                    }
                }
            } catch (Throwable t) {
                Log.e(TAG, "ERR " + name + " " + t);
            }
        }
        Log.i(TAG, "END fields=" + fields + " nulls=" + nulls);
    }

    private static String escape(String s) {
        return s.replace("\\", "\\\\").replace("\t", "\\t").replace("\n", "\\n").replace("\r", "\\r");
    }
}
