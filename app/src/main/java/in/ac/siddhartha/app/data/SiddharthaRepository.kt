package `in`.ac.siddhartha.app.data

object SiddharthaRepository {

    val collegeInfo = CollegeInfo(
        name = "Siddhartha Institute of Engineering & Technology",
        shortName = "SIET Ibrahimpatnam",
        society = "G P Educational Society",
        affiliation = "Affiliated to JNTU Hyderabad (JNTUH)",
        approvals = "Approved by AICTE & Accredited by NBA",
        established = 2008,
        eamcetCode = "TP (SIDD)",
        campusSize = "10 Acres",
        address = "Vinobanagar, 2 Km from Ibrahimpatnam on Nagarjunasagar Road, 30 Km from Hyderabad, Rangareddy Dist., Telangana - 501506",
        phone = "+91 78937 44445",
        email = "info@siddhartha.ac.in",
        website = "https://www.siddhartha.ac.in/",
        vision = "To be a pioneer institute and leader in engineering education whose primary concern would be the development of the human race and betterment of society through their knowledge, technological understanding and the spirit of progress.",
        missions = listOf(
            "IM1 - To create a conducive environment for student centric learning and industry institute interaction.",
            "IM2 - To integrate state-of-the-art infrastructure, facilities and cutting-edge academic delivery.",
            "IM3 - To develop and nurture socially conscious technocrats through continuing education and research."
        ),
        qualityPolicy = "We at Siddhartha Institute of Engineering & Technology endeavor to uphold excellence in all aspects by adopting best practices in effort and effect."
    )

    val departments = listOf(
        Department(
            id = "cse",
            code = "CSE",
            name = "Computer Science & Engineering",
            level = ProgramLevel.UG,
            intake = 360,
            establishedYear = 2008,
            overview = "Established in 2008 with an intake of 60 and expanded to 360 in 2025-26, the CSE department features experienced faculty including Professors, Associate Professors, and Doctorates, supported by full-fledged laboratories and IBM servers.",
            highlights = listOf(
                "Intake expanded to 360 UG seats + 18 M.Tech CSE seats",
                "9+ Doctorates and experienced faculty team",
                "Dedicated PG & Project Labs with Wi-Fi and licensed software",
                "Regular workshops on DevOps, Cloud, and Full-Stack Development"
            ),
            careerPaths = listOf("Software Engineer", "Full-Stack Developer", "Cloud Architect", "DevOps Engineer"),
            webUrl = "https://www.siddhartha.ac.in/cse.php"
        ),
        Department(
            id = "cse_aiml",
            code = "CSM",
            name = "CSE – Artificial Intelligence & Machine Learning",
            level = ProgramLevel.UG,
            intake = 180,
            establishedYear = 2020,
            overview = "Focuses on deep learning, generative AI, neural networks, computer vision, and intelligent systems with strong industry-institute collaboration and CSI student chapter activities.",
            highlights = listOf(
                "180 annual intake in B.Tech CSE (AI & ML)",
                "Hands-on workshops on Generative AI and LLM applications",
                "Active CSI Student Chapter, MOUs, and Department Magazine",
                "Research publications and faculty-led innovation projects"
            ),
            careerPaths = listOf("ML Engineer", "AI Research Scientist", "NLP Engineer", "Computer Vision Specialist"),
            webUrl = "https://www.siddhartha.ac.in/cse_aiml.php"
        ),
        Department(
            id = "cse_ds",
            code = "CSD",
            name = "CSE – Data Science",
            level = ProgramLevel.UG,
            intake = 120,
            establishedYear = 2020,
            overview = "Equips students with statistical modeling, big data analytics, Python data pipelines, and business intelligence under the SR23/SR25 academic regulations.",
            highlights = listOf(
                "120 annual intake in B.Tech CSE (Data Science)",
                "Special AI Tools & Data Analytics workshops for III & IV Year students",
                "Strong foundation in Python, R, Data Mining, and Visualization",
                "Industry-ready capstone projects and TASK/EduSkills training"
            ),
            careerPaths = listOf("Data Scientist", "Data Analyst", "BI Engineer", "Big Data Developer"),
            webUrl = "https://www.siddhartha.ac.in/"
        ),
        Department(
            id = "ece",
            code = "ECE",
            name = "Electronics & Communication Engineering",
            level = ProgramLevel.UG,
            intake = 120,
            establishedYear = 2008,
            overview = "Blends core electronics, VLSI, embedded systems, IoT, and modern communication technologies with hands-on PCB design workshops like AUTOMATEK and IoT Hackathons.",
            highlights = listOf(
                "120 annual intake in B.Tech ECE",
                "AUTOMATEK PCB Design & Embedded Systems workshops",
                "National Level Hackathon on IoT Enabled Solutions",
                "Advanced Digital Signal Processing & VLSI Laboratories"
            ),
            careerPaths = listOf("VLSI Design Engineer", "Embedded Systems Developer", "IoT Architect", "Telecom Engineer"),
            webUrl = "https://www.siddhartha.ac.in/"
        ),
        Department(
            id = "eee",
            code = "EEE",
            name = "Electrical & Electronics Engineering",
            level = ProgramLevel.UG,
            intake = 60,
            establishedYear = 2008,
            overview = "Covers power systems, electrical machines, power electronics, control systems, and renewable energy integration with regular industrial visits and technical exhibitions.",
            highlights = listOf(
                "60 annual intake in B.Tech EEE",
                "Industrial exposure to Telangana power grid & energy transformation",
                "PCB Design & Automation workshops jointly with ECE",
                "High-voltage, Machines, and Power Electronics Labs"
            ),
            careerPaths = listOf("Power Systems Engineer", "Control Systems Engineer", "EV Powertrain Engineer", "Energy Analyst"),
            webUrl = "https://www.siddhartha.ac.in/eee.php"
        ),
        Department(
            id = "civil",
            code = "CIVIL",
            name = "Civil Engineering",
            level = ProgramLevel.UG,
            intake = 60,
            establishedYear = 2008,
            overview = "Trains engineers in structural analysis, geotechnical engineering, transportation, and water resources with practical field trips such as the Shivannaguda Balancing Reservoir.",
            highlights = listOf(
                "60 annual intake in B.Tech Civil Engineering",
                "Regular field trips to major reservoirs & infrastructure projects",
                "Material Testing, Surveying, CAD, and Concrete Technology Labs",
                "Focus on sustainable and green infrastructure design"
            ),
            careerPaths = listOf("Structural Engineer", "Site / Project Engineer", "Geotechnical Consultant", "Urban Planner"),
            webUrl = "https://www.siddhartha.ac.in/"
        ),
        Department(
            id = "mech",
            code = "MECH",
            name = "Mechanical Engineering",
            level = ProgramLevel.UG,
            intake = 60,
            establishedYear = 2008,
            overview = "Develops core competencies in thermal engineering, manufacturing, CAD/CAM, robotics, and industrial automation.",
            highlights = listOf(
                "60 annual intake in B.Tech Mechanical Engineering",
                "CAD/CAM, Metrology, Thermal, and Fluid Mechanics Labs",
                "Industry-oriented fabrication & design projects",
                "Hands-on workshop and CNC machining exposure"
            ),
            careerPaths = listOf("Design Engineer", "Manufacturing Engineer", "Thermal Analyst", "Automotive Engineer"),
            webUrl = "https://www.siddhartha.ac.in/"
        ),
        Department(
            id = "mtech_cse",
            code = "M.Tech CSE",
            name = "M.Tech – Computer Science & Engineering",
            level = ProgramLevel.PG,
            intake = 18,
            establishedYear = 2010,
            overview = "Postgraduate program focusing on advanced algorithms, distributed computing, machine learning, and research-driven thesis work.",
            highlights = listOf(
                "18 seats via GATE / TS PGCET",
                "Dedicated PG Research Lab with Wi-Fi connectivity",
                "Publication support in IEEE / Springer / Scopus journals"
            ),
            careerPaths = listOf("Senior Software Engineer", "Research Associate", "Academician", "Systems Architect"),
            webUrl = "https://www.siddhartha.ac.in/mtech.php"
        ),
        Department(
            id = "mtech_vlsi",
            code = "M.Tech VLSI",
            name = "M.Tech – VLSI & Embedded Systems",
            level = ProgramLevel.PG,
            intake = 18,
            establishedYear = 2012,
            overview = "Specialized postgraduate program in ASIC/FPGA design, low-power VLSI, and real-time embedded architectures.",
            highlights = listOf(
                "18 seats via GATE / TS PGCET",
                "Industry-standard EDA tools and FPGA kits",
                "Research focus on SoC and IoT hardware design"
            ),
            careerPaths = listOf("ASIC Verification Engineer", "FPGA Design Engineer", "Embedded Firmware Lead"),
            webUrl = "https://www.siddhartha.ac.in/mtech.php"
        ),
        Department(
            id = "mba",
            code = "MBA",
            name = "Master of Business Administration",
            level = ProgramLevel.MBA,
            intake = 180,
            establishedYear = 2009,
            overview = "Two-year postgraduate management program admitted via TS ICET, cultivating leadership, finance, HR, marketing, and entrepreneurial skills.",
            highlights = listOf(
                "180 annual intake via TS ICET",
                "Cross-disciplinary teamwork & corporate communication training",
                "Case-study pedagogy, internships, and placement cell support"
            ),
            careerPaths = listOf("Business Analyst", "Financial Manager", "HR Specialist", "Marketing Lead"),
            webUrl = "https://www.siddhartha.ac.in/mba.php"
        ),
        Department(
            id = "hs",
            code = "H&S",
            name = "Humanities & Sciences",
            level = ProgramLevel.HS,
            intake = 0,
            establishedYear = 2008,
            overview = "Comprises English, Mathematics, Physics, Chemistry, and Environmental Sciences. Builds the conceptual foundation for first-year B.Tech students along with soft skills and communication training.",
            highlights = listOf(
                "Five core disciplines supporting all B.Tech branches",
                "Experienced faculty from premier universities (OU, JNTU)",
                "Dedicated Soft Skills & Communication Labs",
                "Organizes Annual Student Induction & Literature Club events"
            ),
            careerPaths = listOf("Foundation for Engineering", "Communication & Leadership"),
            webUrl = "https://www.siddhartha.ac.in/h&s.php"
        )
    )

    val latestNews = listOf(
        NewsItem(
            id = "n1",
            title = "Department of CSE Conducting \"Two-Day Workshop on DevOps and Its Applications\"",
            date = "29–30 Sep 2026",
            category = "Workshop",
            department = "CSE"
        ),
        NewsItem(
            id = "n2",
            title = "Department of CSE(DS) Conducting \"Two-Day Workshop on Special AI Tools on Data Analytics\" for III Year",
            date = "25–26 Sep 2026",
            category = "Workshop",
            department = "CSE (DS)"
        ),
        NewsItem(
            id = "n3",
            title = "Department of CSE(DS) Conducting \"Two-Day Workshop on Special AI Tools on Data Analytics\" for IV Year",
            date = "23–24 Sep 2026",
            category = "Workshop",
            department = "CSE (DS)"
        ),
        NewsItem(
            id = "n4",
            title = "IIC of SIET Organizing \"SMART INDIA HACKATHON 2026\"",
            date = "18 Sep 2026",
            category = "Hackathon",
            department = "IIC"
        ),
        NewsItem(
            id = "n5",
            title = "2-Day \"AUTOMATEK-2026\" PCB Design Workshop for ECE & EEE II Year Students",
            date = "17–18 Sep 2026",
            category = "Workshop",
            department = "ECE & EEE"
        ),
        NewsItem(
            id = "n6",
            title = "Department of CSE(AI&ML) Conducting \"Two-Day Workshop on Generative AI\"",
            date = "16–17 Sep 2026",
            category = "Workshop",
            department = "CSE (AI&ML)"
        ),
        NewsItem(
            id = "n7",
            title = "Fresher's Day Celebrations 2026",
            date = "11 Sep 2026",
            category = "Campus Event",
            department = "All"
        ),
        NewsItem(
            id = "n8",
            title = "Teacher's Day Celebrations & Faculty Felicitation by Management",
            date = "05 Sep 2026",
            category = "Celebration",
            department = "All"
        ),
        NewsItem(
            id = "n9",
            title = "Literature Club INKWELL Elocution Competition & Open MIC Program",
            date = "03–05 Sep 2026",
            category = "Cultural",
            department = "H&S"
        ),
        NewsItem(
            id = "n10",
            title = "Department of Civil Engineering Field Trip to Shivannaguda Balancing Reservoir",
            date = "Sep 2026",
            category = "Field Trip",
            department = "CIVIL"
        ),
        NewsItem(
            id = "n11",
            title = "Congratulating Students Selected in EXCELR Raising Excellence",
            date = "Sep 2026",
            category = "Placement",
            department = "T&P"
        ),
        NewsItem(
            id = "n12",
            title = "EEE Students Visited Exhibition on \"Transformation of Electricity in Telangana\" at Khairatabad",
            date = "24 Aug 2026",
            category = "Industrial Visit",
            department = "EEE"
        )
    )

    val admissionCategories = listOf(
        AdmissionCategory(
            title = "B.Tech – Category 'A' (Convener Quota)",
            quota = "70% of Intake",
            exam = "TS EAMCET",
            description = "Admissions are made by the Telangana Council of Higher Education (TSCHE) through the common entrance test TS EAMCET."
        ),
        AdmissionCategory(
            title = "B.Tech – Category 'B' (Management Quota)",
            quota = "30% of Intake",
            exam = "Merit / TSCHE Guidelines",
            description = "Admissions are made directly by the college based on merit as per the guidelines issued by TSCHE."
        ),
        AdmissionCategory(
            title = "B.Tech – Lateral Entry (2nd Year)",
            quota = "10% Over & Above Intake",
            exam = "TS ECET",
            description = "Diploma holders are admitted directly into the 2nd Year of B.Tech based on the rank obtained in the Engineering Common Entrance Test (ECET)."
        ),
        AdmissionCategory(
            title = "M.Tech Postgraduate",
            quota = "18 Seats per Specialization",
            exam = "GATE / TS PGCET",
            description = "Admissions to M.Tech (CSE & VLSI & Embedded Systems) are based on valid GATE or TS PGCET rank."
        ),
        AdmissionCategory(
            title = "MBA Postgraduate",
            quota = "180 Seats",
            exam = "TS ICET",
            description = "Admissions to the 2-year Master of Business Administration programme are based on the rank obtained in TS ICET."
        )
    )

    val feeStructures = listOf(
        FeeStructure(
            programTitle = "B.Tech Fee Structure (4 Years)",
            headers = listOf("Fee Component", "Yr I", "Yr II", "Yr III", "Yr IV"),
            rows = listOf(
                FeeRow("Tuition Fee", listOf("₹68,000", "₹68,000", "₹68,000", "₹68,000")),
                FeeRow("Bus Fee (Optional)", listOf("₹30,000", "₹30,000", "₹30,000", "₹30,000")),
                FeeRow("JNTU Fee", listOf("₹5,500", "₹2,500", "₹2,500", "₹2,500"))
            )
        ),
        FeeStructure(
            programTitle = "M.Tech Fee Structure (4 Semesters)",
            headers = listOf("Fee Component", "Sem I", "Sem II", "Sem III", "Sem IV"),
            rows = listOf(
                FeeRow("Tuition Fee", listOf("₹40,000", "₹40,000", "₹40,000", "₹40,000")),
                FeeRow("JNTU Fee", listOf("₹7,500", "-", "₹5,000", "-"))
            )
        ),
        FeeStructure(
            programTitle = "MBA Fee Structure (2 Years)",
            headers = listOf("Fee Component", "Year I", "Year II"),
            rows = listOf(
                FeeRow("Tuition Fee", listOf("₹48,000", "₹48,000")),
                FeeRow("JNTU Fee", listOf("₹5,500", "₹2,500"))
            )
        )
    )

    val facilities = listOf(
        Facility(
            id = "library",
            title = "Central Library & Digital Info Centre",
            subtitle = "Extensive volumes, e-journals & DELNET/IEEE access",
            description = "Well-stocked central library with textbooks, reference volumes, national/international journals, digital library terminals, and quiet reading halls."
        ),
        Facility(
            id = "internet",
            title = "High-Speed Internet & Computing Labs",
            subtitle = "Campus-wide Wi-Fi & 180+ networked systems",
            description = "Dedicated computer centers with IBM servers, licensed engineering software, high-speed leased-line internet, and separate UG/PG project labs."
        ),
        Facility(
            id = "transport",
            title = "College Transport Fleet",
            subtitle = "Covering Hyderabad & Ranga Reddy routes",
            description = "Fleet of college buses connecting major points across Hyderabad, LB Nagar, Dilsukhnagar, Uppal, Ibrahimpatnam, and surrounding areas."
        ),
        Facility(
            id = "hostel",
            title = "Separate Hostels",
            subtitle = "Safe, hygienic residential facilities",
            description = "Well-maintained hostel accommodation with 24/7 security, nutritious dining, study hours, and medical support."
        ),
        Facility(
            id = "sports",
            title = "Sports & Athletics",
            subtitle = "Sports@Siddhartha – Indoor & Outdoor arenas",
            description = "Spacious playgrounds for cricket, football, volleyball, basketball, athletics, and indoor games for table tennis, chess, and carroms."
        ),
        Facility(
            id = "cafeteria",
            title = "Cafeteria & Medical Aid",
            subtitle = "Hygienic food court & on-campus first aid",
            description = "Clean cafeteria serving fresh meals and snacks, alongside an on-campus medical room for student and staff health care."
        )
    )

    val placementHighlights = listOf(
        "Training & Placement Cell conducting aptitude, coding, and mock interview bootcamps",
        "Partnerships with TASK (Telangana Academy for Skill and Knowledge) & EduSkills",
        "Active Institute Innovation Council (IIC) & Entrepreneurship Development Cell (EDC)",
        "Recent student selections in EXCELR Raising Excellence and leading IT/Core firms",
        "Mandatory internships and industry-certified skill tracks (AWS, DevOps, AI/ML)"
    )

    val committees = listOf(
        "Governing Body & Academic Council",
        "Training & Placement Cell",
        "Anti-Ragging & Anti-Drug Committee",
        "Grievance Redressal & SC/ST/OBC Committees",
        "Research & Development (R&D) & IPR Cell",
        "Institute Innovation Interaction Cell (IIIC)",
        "Entrepreneurship Development Cell (EDC)",
        "IQAC (Internal Quality Assurance Cell) & RTI Cell"
    )

    val quickLinks = listOf(
        QuickLink("Official Website", "siddhartha.ac.in", "https://www.siddhartha.ac.in/"),
        QuickLink("Admissions & Application", "Procedure, Fees & Form", "https://www.siddhartha.ac.in/admissions.php"),
        QuickLink("SR23 / SR25 Syllabus", "Academic Syllabus Portal", "https://www.siddhartha.ac.in/sr23_syllabus.php"),
        QuickLink("Programmes & Intake", "B.Tech, M.Tech & MBA", "https://www.siddhartha.ac.in/Programs.php"),
        QuickLink("Academic Council", "Governance & Leadership", "https://www.siddhartha.ac.in/council.php"),
        QuickLink("Committees", "Statutory & Student Cells", "https://www.siddhartha.ac.in/committees.php")
    )
}
