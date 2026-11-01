// Runs once the project has been generated.
def projectDir = new File(request.outputDirectory, request.artifactId)
def kotlin = Boolean.parseBoolean(request.properties.getProperty('kotlin', 'false'))

// Every module ships Java and Kotlin sources: keep only the selected language.
def unusedLanguage = kotlin ? 'java' : 'kotlin'
['domain', 'application', 'infrastructure', 'presentation'].each { module ->
    ['main', 'test'].each { scope ->
        def dir = new File(projectDir, "${request.artifactId}-${module}/src/${scope}/${unusedLanguage}")
        if (dir.exists()) {
            dir.deleteDir()
        }
    }
}

// Dotfiles are excluded from the archetype jar: the template is shipped as "gitignore".
def gitignore = new File(projectDir, 'gitignore')
if (gitignore.exists()) {
    gitignore.renameTo(new File(projectDir, '.gitignore'))
}

// File permissions are not preserved by the archetype plugin.
def mvnw = new File(projectDir, 'mvnw')
if (mvnw.exists()) {
    mvnw.setExecutable(true, false)
}
