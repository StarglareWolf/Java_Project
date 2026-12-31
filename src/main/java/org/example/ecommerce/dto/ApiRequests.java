package org.example.ecommerce.dto;

public final class ApiRequests {
    private ApiRequests() {}

    public record Auth(String username, String password) {}

    public record UpdatePassword(String username, String password, String newpassword) {}
    public record TodoAdd(String title, String content){}
    public record TodoId(Integer id){}
    public record TodoTitle(Integer id, String title){}
    public record TodoContent(Integer id, String content){}
}
