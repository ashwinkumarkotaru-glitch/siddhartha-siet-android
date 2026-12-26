package `in`.ac.siddhartha.app.navigation

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Apartment
import androidx.compose.material.icons.rounded.Assignment
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import `in`.ac.siddhartha.app.data.SiddharthaRepository
import `in`.ac.siddhartha.app.ui.screens.AcademicsScreen
import `in`.ac.siddhartha.app.ui.screens.AdmissionsScreen
import `in`.ac.siddhartha.app.ui.screens.CampusScreen
import `in`.ac.siddhartha.app.ui.screens.ContactScreen
import `in`.ac.siddhartha.app.ui.screens.DepartmentDetailScreen
import `in`.ac.siddhartha.app.ui.screens.HomeScreen
import `in`.ac.siddhartha.app.ui.screens.WebPortalScreen

sealed class BottomTab(val route: String, val label: String, val icon: ImageVector) {
    data object Home : BottomTab("home", "Home", Icons.Rounded.Home)
    data object Academics : BottomTab("academics", "Academics", Icons.Rounded.School)
    data object Admissions : BottomTab("admissions", "Admissions", Icons.Rounded.Assignment)
    data object Campus : BottomTab("campus", "Campus", Icons.Rounded.Apartment)
    data object Contact : BottomTab("contact", "Contact", Icons.Rounded.Call)
}

@Composable
fun SiddharthaAppRoot() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val tabs = listOf(
        BottomTab.Home,
        BottomTab.Academics,
        BottomTab.Admissions,
        BottomTab.Campus,
        BottomTab.Contact
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val showBottomBar = tabs.any { tab ->
        currentDestination?.hierarchy?.any { it.route == tab.route } == true
    }

    val openWebPortal: (String, String) -> Unit = { title, url ->
        val encodedTitle = Uri.encode(title)
        val encodedUrl = Uri.encode(url)
        navController.navigate("web/$encodedTitle/$encodedUrl")
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    tabs.forEach { tab ->
                        val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(tab.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(tab.icon, contentDescription = tab.label) },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = BottomTab.Home.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(BottomTab.Home.route) {
                HomeScreen(
                    onNavigateToAcademics = {
                        navController.navigate(BottomTab.Academics.route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onNavigateToAdmissions = {
                        navController.navigate(BottomTab.Admissions.route) {
                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onOpenWebPortal = openWebPortal,
                    onCallCollege = { dialCollege(context) }
                )
            }

            composable(BottomTab.Academics.route) {
                AcademicsScreen(
                    onSelectDepartment = { dept ->
                        navController.navigate("department/${dept.id}")
                    },
                    onOpenSyllabusPortal = {
                        openWebPortal("Academic Syllabus", "https://www.siddhartha.ac.in/sr23_syllabus.php")
                    }
                )
            }

            composable(BottomTab.Admissions.route) {
                AdmissionsScreen(
                    onOpenOfficialAdmissions = {
                        openWebPortal("SIET Admissions", "https://www.siddhartha.ac.in/admissions.php")
                    },
                    onSendInquiryEmail = { name, phone, email, course, rank ->
                        sendAdmissionEmail(context, name, phone, email, course, rank)
                    }
                )
            }

            composable(BottomTab.Campus.route) {
                CampusScreen()
            }

            composable(BottomTab.Contact.route) {
                ContactScreen(
                    onCallCollege = { dialCollege(context) },
                    onEmailCollege = { emailCollege(context) },
                    onOpenMap = { openCampusMap(context) },
                    onOpenWebLink = openWebPortal
                )
            }

            composable(
                route = "department/{deptId}",
                arguments = listOf(navArgument("deptId") { type = NavType.StringType })
            ) { backStackEntry ->
                val deptId = backStackEntry.arguments?.getString("deptId")
                val dept = SiddharthaRepository.departments.find { it.id == deptId }
                if (dept != null) {
                    DepartmentDetailScreen(
                        department = dept,
                        onBack = { navController.popBackStack() },
                        onOpenWebPage = openWebPortal
                    )
                }
            }

            composable(
                route = "web/{title}/{url}",
                arguments = listOf(
                    navArgument("title") { type = NavType.StringType },
                    navArgument("url") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val title = Uri.decode(backStackEntry.arguments?.getString("title") ?: "SIET Portal")
                val url = Uri.decode(backStackEntry.arguments?.getString("url") ?: SiddharthaRepository.collegeInfo.website)
                WebPortalScreen(
                    title = title,
                    url = url,
                    onBack = { navController.popBackStack() },
                    onOpenExternalBrowser = { externalUrl ->
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(externalUrl))
                        context.startActivity(intent)
                    }
                )
            }
        }
    }
}

private fun dialCollege(context: Context) {
    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:+917893744445"))
    context.startActivity(intent)
}

private fun emailCollege(context: Context) {
    val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:info@siddhartha.ac.in"))
    context.startActivity(intent)
}

private fun openCampusMap(context: Context) {
    val uri = Uri.parse("geo:17.1932,78.6477?q=Siddhartha+Institute+of+Engineering+and+Technology+Ibrahimpatnam")
    val intent = Intent(Intent.ACTION_VIEW, uri)
    context.startActivity(intent)
}

private fun sendAdmissionEmail(
    context: Context,
    name: String,
    phone: String,
    email: String,
    course: String,
    rank: String
) {
    val body = buildString {
        appendLine("Admission Inquiry - Siddhartha Institute of Engineering & Technology")
        appendLine("--------------------------------------------------")
        appendLine("Candidate Name: $name")
        appendLine("Course Applied: $course")
        appendLine("Phone: $phone")
        appendLine("Email: ${email.ifBlank { "Not provided" }}")
        appendLine("Entrance Rank: ${rank.ifBlank { "Not provided" }}")
    }
    val intent = Intent(Intent.ACTION_SENDTO).apply {
        data = Uri.parse("mailto:info@siddhartha.ac.in")
        putExtra(Intent.EXTRA_SUBJECT, "Admission Inquiry: $course - $name")
        putExtra(Intent.EXTRA_TEXT, body)
    }
    context.startActivity(intent)
}
