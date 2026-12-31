//name: Build Unsigned APK & Release
//
//on:
//push:
//tags:
//- 'v*' # Triggers whenever you push a version tag (e.g., v1.0.0)
//workflow_dispatch: # Allows you to trigger the build manually from the GitHub UI
//
//permissions:
//contents: write # Required to create releases and upload files
//
//jobs:
//build-and-release:
//runs-on: ubuntu-latest
//
//steps:
//- name: Checkout repository
//uses: actions/checkout@v4
//
//- name: Set up JDK 17
//uses: actions/setup-java@v4
//with:
//java-version: '17'
//distribution: 'temurin'
//
//- name: Setup Gradle
//uses: gradle/actions/setup-gradle@v4
//
//- name: Grant execute permission for gradlew
//run: chmod +x gradlew
//
//- name: Build unsigned release APK
//run: ./gradlew assembleRelease
//
//- name: Create GitHub Release & Upload APK
//uses: softprops/action-gh-release@v2
//with:
//files: app/build/outputs/apk/release/app-release-unsigned.apk
//generate_release_notes: true
//# If triggered manually without a tag, fallback to a default tag name
//tag_name: ${{ github.ref_type == 'tag' && github.ref_name || 'untagged-release' }}
