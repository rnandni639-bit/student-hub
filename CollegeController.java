package com.lumina.controller;

import com.lumina.entity.College;
import com.lumina.repository.CollegeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/colleges")
@CrossOrigin(origins = "*")
public class CollegeController {

    private final CollegeRepository collegeRepository;

    public CollegeController(CollegeRepository collegeRepository) {
        this.collegeRepository = collegeRepository;
    }

    /**
     * GET /api/colleges/search?q=IIT
     * Public — no JWT required. Returns up to 20 matching colleges from the database.
     */
    @GetMapping("/search")
    public ResponseEntity<List<CollegeEntry>> search(@RequestParam(defaultValue = "") String q) {
        if (q.isBlank() || q.equalsIgnoreCase("Greater Noida")) {
            // Default to all universities when query is Greater Noida or blank
            List<College> all = collegeRepository.findAll();
            return ResponseEntity.ok(convertToEntry(all.stream().limit(20).collect(Collectors.toList())));
        }

        List<College> matches = collegeRepository.findByNameContainingIgnoreCase(q);
        return ResponseEntity.ok(convertToEntry(matches));
    }

    private List<CollegeEntry> convertToEntry(List<College> colleges) {
        return colleges.stream()
            .map(c -> new CollegeEntry(c.getUniversity(), c.getName(), "Verified", c.getState(), c.getDistrict()))
            .collect(Collectors.toList());
    }

    // DTO — field names must match the frontend exactly
    public static class CollegeEntry {
        public String university;
        public String college;
        public String college_type;
        public String state;
        public String district;

        public CollegeEntry(String university, String college, String college_type, String state, String district) {
            this.university = university;
            this.college = college;
            this.college_type = college_type;
            this.state = state;
            this.district = district;
        }
    }
}
