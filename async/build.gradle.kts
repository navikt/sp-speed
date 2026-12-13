plugins {
    id("no.nav.sykepenger.gradle-plugins.deployable")
}

sykepengerDeployable {
    mainClass = "no.nav.helse.speed.async.AppKt"
}

dependencies {
    api(libs.rapidsAndRivers)
    api(libs.tbdLibs.azureTokenClientDefault)
    api(libs.tbdLibs.speedClient)
    api(libs.tbdLibs.kafka)
    api(libs.sp.libs.record.consumer)
    implementation(libs.sp.libs.logging)

    api(libs.avro)

    testImplementation(libs.sp.libs.testing)
    testImplementation(libs.tbdLibs.rapidsAndRiversTest)
    testImplementation(libs.tbdLibs.mockHttpClient)
    testImplementation(libs.mockk)
}
