package com.itera.pam.p11.solusi

import com.itera.pam.p11.ClockProvider
import com.itera.pam.p11.Counter
import com.itera.pam.p11.SessionLogger
import com.itera.pam.p11.di.appModule
import org.koin.core.context.startKoin
import org.koin.core.context.stopKoin
import org.koin.test.KoinTest
import org.koin.test.inject
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.time.Duration.Companion.seconds
import kotlin.time.TestTimeSource
import kotlin.time.TimeSource

class CounterTestSolusi {
    @Test
    fun counterMenghormatiBatasBawahDanReset() {
        val counter = Counter()
        counter.decrement()
        assertEquals(0, counter.value.value)
        counter.increment()
        counter.increment()
        assertEquals(2, counter.value.value)
        counter.reset()
        assertEquals(0, counter.value.value)
    }
}

class FakeClockProviderSolusi(val source: TestTimeSource = TestTimeSource()) :
    ClockProvider,
    TimeSource by source

class SessionLoggerTestSolusi {
    @Test
    fun durasiSesiSesuaiFakeClock() {
        val fakeClock = FakeClockProviderSolusi()
        val logger = SessionLogger(fakeClock)
        logger.startSession()
        fakeClock.source += 5.seconds
        assertEquals(5.seconds, logger.endSession())
    }
}

class KoinModuleTestSolusi : KoinTest {
    private val counter: Counter by inject()
    private val sessionLogger: SessionLogger by inject()

    @BeforeTest
    fun setup() {
        startKoin { modules(appModule) }
    }

    @AfterTest
    fun tearDown() {
        stopKoin()
    }

    @Test
    fun resolveAppModuleBerhasil() {
        assertNotNull(counter)
        assertNotNull(sessionLogger)
    }
}
