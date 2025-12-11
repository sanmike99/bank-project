package com.project.bank;

import static com.tngtech.archunit.base.DescribedPredicate.alwaysTrue;
import static com.tngtech.archunit.core.domain.JavaClass.Predicates.belongToAnyOf;
import static com.tngtech.archunit.library.Architectures.layeredArchitecture;

import com.tngtech.archunit.base.DescribedPredicate;
import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.core.domain.JavaClass.Predicates;
import com.tngtech.archunit.core.importer.ImportOption.DoNotIncludeTests;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@AnalyzeClasses(packagesOf = Application.class, importOptions = DoNotIncludeTests.class)
class TechnicalStructureTest {

	// prettier-ignore
	@ArchTest
	static final ArchRule respectsTechnicalArchitectureLayers = layeredArchitecture()
		.consideringAllDependencies()
		.layer("Application").definedBy("..application..")
		.layer("Domain").definedBy("..domain..")
		.layer("Infrastructure").definedBy("..infrastructure..")

		.whereLayer("Infrastructure").mayNotBeAccessedByAnyLayer()
		.whereLayer("Application").mayOnlyBeAccessedByLayers("Infrastructure")
		.whereLayer("Domain").mayOnlyBeAccessedByLayers("Application", "Infrastructure")

		.ignoreDependency(belongToAnyOf(Application.class), alwaysTrue())
		.ignoreDependency(
			alwaysTrue(),
			JavaClass.Predicates.resideInAPackage("..infrastructure..")
				.and(Predicates.ENUMS)
		)
		.ignoreDependency(
			DescribedPredicate.not(
				JavaClass.Predicates.resideInAPackage("es.cecabank.gescomer.orchestrator..")
					.or(JavaClass.Predicates.resideInAPackage("es.cecabank.speedcode.."))
			),
			alwaysTrue()
		);

}
