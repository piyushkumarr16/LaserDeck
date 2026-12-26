package com.voyagerroc.laserdeck.ptt.audio

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class VoiceCodecTest {
    private val nb = VoiceCodec.MASK_AMR_NB
    private val wb = VoiceCodec.MASK_AMR_WB
    private val both = nb or wb

    @Test fun prefersWideBandOnlyWhenShared() {
        assertEquals(VoiceCodec.ID_AMR_WB, VoiceCodec.bestCallCodec(both, both))
        assertEquals(VoiceCodec.ID_AMR_WB, VoiceCodec.bestCallCodec(wb, both))
        assertEquals(VoiceCodec.ID_AMR_NB, VoiceCodec.bestCallCodec(both, nb))
        assertEquals(VoiceCodec.ID_AMR_NB, VoiceCodec.bestCallCodec(nb, both))
    }

    @Test fun rejectsEmptyOrDisjointMasks() {
        assertNull(VoiceCodec.bestCallCodec(0, both))
        assertNull(VoiceCodec.bestCallCodec(wb, nb))
        assertNull(VoiceCodec.bestCallCodec(nb, wb))
    }

    @Test fun ignoresUnknownBits() {
        assertNull(VoiceCodec.bestCallCodec(0x80, both))
        assertNull(VoiceCodec.bestCallCodec(0x80, 0x80))
        assertEquals(VoiceCodec.ID_AMR_NB, VoiceCodec.bestCallCodec(0x80 or nb, both))
    }
}
