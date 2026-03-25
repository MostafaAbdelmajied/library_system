public class ManagerApprovalHandler extends ApprovalHandler {
    @Override
    protected boolean canApprove(BorrowRequest request) {
        return request.getRequestedDays() <= 14;
    }

    @Override
    protected String getRoleName() {
        return "Manager";
    }
}
