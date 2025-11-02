package com.ram.library.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.ram.library.model.Books;
import com.ram.library.model.Issue;
import com.ram.library.repository.BooksRepository;
import com.ram.library.repository.IssueRepository;
import com.ram.library.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReportService {

    @Autowired
    private BooksRepository booksRepository;

    @Autowired
    private IssueRepository issueRepository;

    @Autowired
    private MemberRepository memberRepository;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public JsonNode getAvailableBooks() {

        ObjectNode response = objectMapper.createObjectNode();

        List<Books> booksList = booksRepository.findAll()
                .stream()
                .filter(b->b.getAvailableCopies()>0)
                .toList();

        return objectMapper.valueToTree(booksList);
    }

    public JsonNode getAllIssuedBooks() {
        ObjectNode response = objectMapper.createObjectNode();
        List<Issue> issueList = issueRepository.findAll()
                .stream()
                .filter(b->b.getReturnDate()==null)
                .toList();


        ArrayNode arrayNode = objectMapper.createArrayNode();

        for(Issue issue:issueList){
            ObjectNode obj =objectMapper.createObjectNode();

            obj.put("issueId",issue.getIssueId());
            obj.put("memberId",issue.getMember().getMemberId());
            obj.put("bookId",issue.getBooks().getBookId());
            obj.put("issueDate",String.valueOf(issue.getIssueDate()));
            obj.put("dueDate",String.valueOf(issue.getDueDate()));
            obj.put("returnDate",String.valueOf(issue.getReturnDate()));
            obj.put("fineAmount",issue.getFineAmount());

            arrayNode.add(obj);
        }
        response.set("Issue",arrayNode);
        return response;

    }

    public JsonNode getAllOverDueIssuedBooks() {
        ObjectNode response = objectMapper.createObjectNode();
        List<Issue>issueList = issueRepository.findAll()
                .stream()
                .filter(i->i.getReturnDate()==null && i.getDueDate().isBefore(LocalDate.now()))
                .toList();


        ArrayNode arrayNode = objectMapper.createArrayNode();

        for(Issue issue:issueList){
            ObjectNode obj =objectMapper.createObjectNode();

            obj.put("issueId",issue.getIssueId());
            obj.put("memberId",issue.getMember().getMemberId());
            obj.put("bookId",issue.getBooks().getBookId());
            obj.put("issueDate",String.valueOf(issue.getIssueDate()));
            obj.put("dueDate",String.valueOf(issue.getDueDate()));
            obj.put("returnDate",String.valueOf(issue.getReturnDate()));
            obj.put("fineAmount",issue.getFineAmount());

            arrayNode.add(obj);
        }
        response.set("Issue",arrayNode);
        return response;
    }
}
