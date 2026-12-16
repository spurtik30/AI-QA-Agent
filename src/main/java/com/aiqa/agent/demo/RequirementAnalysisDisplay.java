
package com.aiqa.agent.demo;

import com.aiqa.agent.model.RequirementAnalysis;
import com.aiqa.agent.model.AcceptanceCriterion;
import com.aiqa.agent.model.DerivedScenario;
import com.aiqa.agent.model.Finding;
import com.aiqa.agent.model.OverallAssessment;

import java.util.List;

public class RequirementAnalysisDisplay {

    // Main display method: calls all individual display methods
    public static void displayAnalysis(RequirementAnalysis analysis) {

        System.out.println("\n========== AI REQUIREMENT ANALYSIS ==========");

        System.out.println("\nRequirement Summary:");
        System.out.println(analysis.getRequirementSummary());

        System.out.println("\nOverall Status:");
        System.out.println(analysis.getOverallStatus());

        displayAcceptanceCriteria(analysis.getAcceptanceCriteria());
        displayDerivedScenarios(analysis.getDerivedScenarios());
        displayFindings(analysis.getFindings());
        displayMissingInformation(analysis.getMissingInformation());
        displayOverallAssessment(analysis.getOverallAssessment());
        displayRecommendations(analysis.getRecommendations());
    }

    // Display all original acceptance criteria and their assessments
    private static void displayAcceptanceCriteria(List<AcceptanceCriterion> criteria) {

        System.out.println("\n========== ACCEPTANCE CRITERIA ==========");

        if (criteria == null || criteria.isEmpty()) {
            System.out.println("No acceptance criteria found.");
            return;
        }

        for (AcceptanceCriterion criterion : criteria) {

            System.out.println("\nCriterion ID: " + criterion.getCriterionId());
            System.out.println("Description: " + criterion.getDescription());
            System.out.println("Clarity Status: " + criterion.getClarityStatus());
            System.out.println("Assessment: " + criterion.getAssessment());
            System.out.println("Assessment Explanation: " + criterion.getAssessmentExplanation());
            System.out.println("Derived Scenario IDs: " + criterion.getDerivedScenarioIds());
        }
    }

    // Display all generated test scenarios
    private static void displayDerivedScenarios(List<DerivedScenario> scenarios) {

        System.out.println("\n========== DERIVED TEST SCENARIOS ==========");

        if (scenarios == null || scenarios.isEmpty()) {
            System.out.println("No scenarios found.");
            return;
        }

        for (DerivedScenario scenario : scenarios) {

            System.out.println("\nScenario ID: " + scenario.getScenarioId());
            System.out.println("Linked Acceptance Criterion: " + scenario.getAcceptanceCriterionId());
            System.out.println("Title: " + scenario.getTitle());
            System.out.println("Scenario Type: " + scenario.getScenarioType());
            System.out.println("Description: " + scenario.getDescription());
            System.out.println("Expected Result: " + scenario.getExpectedResult());
            System.out.println("Scenario Status: " + scenario.getScenarioStatus());
        }
    }

    // Display issues identified during requirement analysis
    private static void displayFindings(List<Finding> findings) {

        System.out.println("\n========== FINDINGS ==========");

        if (findings == null || findings.isEmpty()) {
            System.out.println("No findings identified.");
            return;
        }

        for (Finding finding : findings) {

            System.out.println("\nFinding ID: " + finding.getFindingId());
            System.out.println("Related Criterion: " + finding.getCriterionId());
            System.out.println("Issue: " + finding.getIssue());
            System.out.println("Severity: " + finding.getSeverity());
            System.out.println("Explanation: " + finding.getExplanation());
            System.out.println("Recommendation: " + finding.getRecommendation());
        }
    }

    // Display information missing from the original requirement
    private static void displayMissingInformation(List<String> missingInformation) {

        System.out.println("\n========== MISSING INFORMATION ==========");

        if (missingInformation == null || missingInformation.isEmpty()) {
            System.out.println("No missing information identified.");
            return;
        }

        for (String information : missingInformation) {
            System.out.println("- " + information);
        }
    }

    // Display overall analysis counts and quality status
    private static void displayOverallAssessment(OverallAssessment assessment) {

        System.out.println("\n========== OVERALL ASSESSMENT ==========");

        if (assessment == null) {
            System.out.println("Overall assessment is unavailable.");
            return;
        }

        System.out.println("Total Acceptance Criteria: " + assessment.getTotalAcceptanceCriteria());
        System.out.println("Clear Acceptance Criteria: " + assessment.getClearAcceptanceCriteria());
        System.out.println("Criteria Needing Clarification: " + assessment.getCriteriaNeedingClarification());
        System.out.println("Adequately Covered Criteria: " + assessment.getAdequatelyCoveredCriteria());
        System.out.println("Criteria Requiring More Scenarios: " + assessment.getCriteriaRequiringMoreScenarios());

        System.out.println("Total Derived Scenarios: " + assessment.getTotalDerivedScenarios());
        System.out.println("Valid Scenarios: " + assessment.getValidScenarios());
        System.out.println("Scenarios Needing Clarification: " + assessment.getScenariosNeedingClarification());

        System.out.println("Quality Status: " + assessment.getQualityStatus());
    }

    // Display AI recommendations
    private static void displayRecommendations(List<String> recommendations) {

        System.out.println("\n========== RECOMMENDATIONS ==========");

        if (recommendations == null || recommendations.isEmpty()) {
            System.out.println("No recommendations available.");
            return;
        }

        for (String recommendation : recommendations) {
            System.out.println("- " + recommendation);
        }
    }
}
