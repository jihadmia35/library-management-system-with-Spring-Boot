package bd.edu.seu.libraryssystem.dto;

import java.util.List;

public record DashboardDto(
        int totalBooks,
        int totalMembers,
        int activeIssued,
        double totalFines,
        List<String> categoryLabels, // For the Pie Chart
        List<Integer> categoryData   // For the Pie Chart
) {}