package `in`.ac.siddhartha.app.data

enum class ProgramLevel(val label: String) {
    UG("B.Tech (UG)"),
    PG("M.Tech (PG)"),
    MBA("MBA (PG)"),
    HS("H & S")
}

data class Department(
    val id: String,
    val code: String,
    val name: String,
    val level: ProgramLevel,
    val intake: Int,
    val establishedYear: Int,
    val overview: String,
    val highlights: List<String>,
    val careerPaths: List<String>,
    val webUrl: String
)

data class NewsItem(
    val id: String,
    val title: String,
    val date: String,
    val category: String,
    val department: String
)

data class FeeRow(
    val label: String,
    val columns: List<String>
)

data class FeeStructure(
    val programTitle: String,
    val headers: List<String>,
    val rows: List<FeeRow>
)

data class AdmissionCategory(
    val title: String,
    val quota: String,
    val exam: String,
    val description: String
)

data class Facility(
    val id: String,
    val title: String,
    val subtitle: String,
    val description: String
)

data class QuickLink(
    val title: String,
    val subtitle: String,
    val url: String
)

data class CollegeInfo(
    val name: String,
    val shortName: String,
    val society: String,
    val affiliation: String,
    val approvals: String,
    val established: Int,
    val eamcetCode: String,
    val campusSize: String,
    val address: String,
    val phone: String,
    val email: String,
    val website: String,
    val vision: String,
    val missions: List<String>,
    val qualityPolicy: String
)
