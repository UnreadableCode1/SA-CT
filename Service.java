public Link create(String ownerId, String url, Instant expiresAt, List<String> tags, @Nullable String code) {
    String finalCode = (code != null&& !code.isBlank()) ? code : generateCode();
    if (repo.findByCode(finalCode).isPresent()) {
        throw new IllegalArgumentException("In use already");
    }
    Link link = Link.builder()
        .code(finalCode)
        .ownerId(ownerId)
        .originalUrl(url)
        .createdAt(Instant.now())
        .expiresAt(expiresAt)
        .tag(tags)
        .build();
    repo.save(link)
    redis.opsForValue().set(cacheKey(finalCode), url);
    return link;
}