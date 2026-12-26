package `in`.ac.siddhartha.app

import `in`.ac.siddhartha.app.data.ProgramLevel
import `in`.ac.siddhartha.app.data.SiddharthaRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SiddharthaRepositoryTest {

    @Test
    fun collegeInfo_hasVerifiedContactAndAffiliation() {
        val info = SiddharthaRepository.collegeInfo
        assertEquals("Siddhartha Institute of Engineering & Technology", info.name)
        assertEquals("https://www.siddhartha.ac.in/", info.website)
        assertEquals("info@siddhartha.ac.in", info.email)
        assertEquals("+91 78937 44445", info.phone)
        assertTrue(info.address.contains("Ibrahimpatnam"))
        assertTrue(info.affiliation.contains("JNTU Hyderabad"))
    }

    @Test
    fun departments_coverAllProgramsAndIntakes() {
        val ugDepts = SiddharthaRepository.departments.filter { it.level == ProgramLevel.UG }
        val pgDepts = SiddharthaRepository.departments.filter { it.level == ProgramLevel.PG }
        val mbaDepts = SiddharthaRepository.departments.filter { it.level == ProgramLevel.MBA }

        assertEquals(7, ugDepts.size)
        assertEquals(2, pgDepts.size)
        assertEquals(1, mbaDepts.size)
        assertEquals(960, ugDepts.sumOf { it.intake })
        assertEquals(36, pgDepts.sumOf { it.intake })
        assertEquals(180, mbaDepts.sumOf { it.intake })
    }

    @Test
    fun feeStructures_andNews_arePopulated() {
        assertEquals(3, SiddharthaRepository.feeStructures.size)
        assertTrue(SiddharthaRepository.latestNews.isNotEmpty())
        assertTrue(SiddharthaRepository.facilities.size >= 6)
    }
}
