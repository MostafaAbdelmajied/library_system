public abstract class ApprovalHandler {
    private ApprovalHandler nextHandler;

    public ApprovalHandler setNext(ApprovalHandler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }

    public boolean handle(BorrowRequest request) {
        if (canApprove(request)) {
            System.out.println(getRoleName() + " approved the request for " + request.getRequestedDays() + " days.");
            return true;
        }

        if (nextHandler != null) {
            System.out.println(getRoleName() + " escalated the request.");
            return nextHandler.handle(request);
        }

        System.out.println("No approval handler could process the request.");
        return false;
    }

    protected abstract boolean canApprove(BorrowRequest request);
    protected abstract String getRoleName();
}
