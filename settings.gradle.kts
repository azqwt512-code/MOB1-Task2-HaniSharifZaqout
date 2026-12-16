pluginManagement { repositories { google(); mavenCentral(); gradlePluginPortal() } }
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories { google(); mavenCentral() }
}
rootProject.name = "MOB1-Task2-HaniSharifZaqout"
include(":DiceRoller", ":Lemonade", ":TipCalculator", ":Affirmations", ":CoursesList")
