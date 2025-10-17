public record CreateLinkReq(
  @jakarta.validation.constraints.NotBlank String url,
  String code,                 
  Instant expiresAt,
  List<String> tags
) {}
