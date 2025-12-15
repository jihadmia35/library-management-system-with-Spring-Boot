// UI Logic Only - No Data Handling

function openBookModal() {
    document.getElementById('bookModal').classList.remove('hidden');
}

function closeBookModal() {
    document.getElementById('bookModal').classList.add('hidden');
}

function openMemberModal() {
    document.getElementById('memberModal').classList.remove('hidden');
}

function closeMemberModal() {
    document.getElementById('memberModal').classList.add('hidden');
}

function openIssueModal() {
    document.getElementById('issueModal').classList.remove('hidden');
}

function closeIssueModal() {
    document.getElementById('issueModal').classList.add('hidden');
}

// New Functions for Vendor
function openVendorModal() {
    document.getElementById('vendorModal').classList.remove('hidden');
}

function closeVendorModal() {
    document.getElementById('vendorModal').classList.add('hidden');
}

// General Modal Close on Outside Click
window.onclick = function(event) {
    if (event.target.classList.contains('bg-opacity-50')) {
        event.target.classList.add('hidden');
    }
}

function showToast(message) {
    const toast = document.getElementById('toast');
    const toastMessage = document.getElementById('toastMessage');

    toastMessage.innerText = message;
    toast.classList.remove('hidden', 'translate-y-0');
    toast.classList.add('-translate-y-2');

    setTimeout(() => {
        toast.classList.add('hidden');
        toast.classList.remove('-translate-y-2');
    }, 3000);
}