package dev.c60.springai;

import java.util.List;

record CodeReview(String verdict, List<String> problems, String fixedCode) {
}
