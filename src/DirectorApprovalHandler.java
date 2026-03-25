public class DirectorApprovalHandler extends ApprovalHandler {
    @Override
    protected boolean canApprove(BorrowRequest request) {
        return request.getRequestedDays() >= 15;
    }

    @Override
    protected String getRoleName() {
        return "Director";
    }
}
