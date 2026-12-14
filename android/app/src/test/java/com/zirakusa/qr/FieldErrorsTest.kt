package com.zirakusa.qr

import com.zirakusa.qr.data.MapValues
import com.zirakusa.qr.data.Payload
import com.zirakusa.qr.data.Type
import com.zirakusa.qr.ui.QrState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

/** «Crear» says each problem under the field it belongs to, and only once something is typed there. */
class FieldErrorsTest {
    @Test fun eachProblemHasItsField() {
        assertEquals(Payload.Spot.URL, Payload.spot(Payload.Problem.BAD_LINK))
        assertEquals(Payload.Spot.EMAIL, Payload.spot(Payload.Problem.BAD_EMAIL))
        assertEquals(Payload.Spot.END, Payload.spot(Payload.Problem.BAD_END))
        assertNull(Payload.spot(Payload.Problem.EMPTY))
        assertNull(Payload.spot(null))
    }

    @Test fun anEmptyFieldIsNotAnErrorYet() {
        val state = QrState(MapValues())
        state.type = Type.LINK
        assertNull(state.problemAt(Payload.Spot.URL))
        assertFalse(state.problemUnderField)
        state.form = state.form.copy(url = "https://")
        assertEquals(Payload.Problem.BAD_LINK, state.problemAt(Payload.Spot.URL))
        assertNull(state.problemAt(Payload.Spot.EMAIL))
        assertTrue(state.problemUnderField)
    }

    @Test fun cameraRetryOpensItAgain() {
        val state = QrState(MapValues())
        state.cameraFailed = true
        state.retryCamera()
        assertFalse(state.cameraFailed)
        assertEquals(1, state.cameraAttempt)
    }
}
