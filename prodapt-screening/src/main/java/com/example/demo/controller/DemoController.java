package com.example.demo.controller;

import com.example.demo.entity.History;
import com.example.demo.exception.InvalidInputException;
import com.example.demo.repository.HistoryRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author srinivasa
 */
@Tag(
        name = "String Transformer REST APIs",
        description = "REST APIs to manipulate strings by removing first and last characters, " +
                "replacing special characters, and storing transformation history. " +
                "Includes endpoints to process input strings and retrieve history records."
)
@RestController
@RequestMapping("/api/v1/demo")
public class DemoController {

    private static final Logger log = LoggerFactory.getLogger(DemoController.class);

    private final HistoryRepository historyRepository;

    public DemoController(HistoryRepository historyRepository) {
        this.historyRepository = historyRepository;
    }

    /**
     * Removes the first and last characters from the provided string,
     * replaces special characters with underscores, and saves the result
     * in the database.
     *
     * @param original the input string to transform
     * @return the modified string (or error response if invalid input)
     */
    @Operation(
            summary = "Remove first and last characters from a string",
            description = "Transforms input string by replacing special characters with underscores " +
                          "and removing the first and last characters. Returns 400 if length < 2."
    )
    @ApiResponse(
            responseCode = "200",
            description = "String transformed successfully"
    )
    @ApiResponse(
            responseCode = "400",
            description = "Invalid input string (length < 2)"
    )

    @GetMapping("/remove")
    public ResponseEntity<String> remove(@RequestParam("original") String original) {
        log.info("Received request to /remove with input: {}", original);

        if (original == null || original.length() < 2) {
            log.warn("Invalid input: '{}'. Throwing InvalidInputException.", original);
            throw new InvalidInputException("Input string must have length >= 2");
        }

        // Step 1: Replace any non-alphanumeric character with '_'
        String normalized = original.replaceAll("[^a-zA-Z0-9]", "_");
        log.debug("After replacing special characters: '{}'", normalized);

        // Step 2: Remove first and last character
        String result;
        if (normalized.length() == 2) {
            result = "";
        } else {
            result = StringUtils.substring(normalized, 1, normalized.length() - 1);
        }

        log.info("Processed result for '{}': '{}'", original, result);

        // Save transformation to DB
        History history = new History(normalized, result, LocalDateTime.now());
        historyRepository.save(history);
        log.debug("Saved history: original='{}', result='{}', timestamp={}",
                normalized, result, history.getTimestamp());

        return ResponseEntity.ok(result);
    }





    /**
     * Fetches all stored string transformation history records.
     *
     * @return list of {@link History} entities
     */

    @Operation(
            summary = "Fetch all string transformation history",
            description = "Returns a list of all previously transformed strings along with " +
                    "their original values and timestamps from the H2 database."
    )
    @ApiResponse(
            responseCode = "200",
            description = "History records retrieved successfully"
    )
    @GetMapping("/history")
    public List<History> getHistory() {
        log.info("Fetching transformation history...");
        List<History> histories = historyRepository.findAll();
        log.debug("Fetched {} history records", histories.size());
        return histories;
    }
}