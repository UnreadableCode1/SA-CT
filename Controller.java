@PostMapping
public LinkDto create(@AuthenticationPrincipal UserPrincipal me, 
                      @Valid @RequestBody CreateLinkReq req) {
  Link link = service.create(me.getId(), req.url(), req.expiresAt(), req.tags(), req.code());
  return LinkDto.from(link);
}