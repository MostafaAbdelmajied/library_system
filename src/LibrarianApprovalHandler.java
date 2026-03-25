public class LibrarianApprovalHandler extends ApprovalHandler {
    @Override
    protected boolean canApprove(BorrowRequest request) {
        return request.getRequestedDays() <= 7;
    }

    @Override
    protected String getRoleName() {
        return "Librarian";
    }
}
