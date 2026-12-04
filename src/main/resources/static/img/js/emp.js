
function updateDesignations() {
    const department = document.getElementById("department").value;
    const designation = document.getElementById("designation");

    // Clear previous options
    designation.innerHTML = '<option value="">Select Designation</option>';

    let options = [];

    if (department === "Development") {
        options = ["Software Engineer", "Senior Developer", "Team Lead"];
    } else if (department === "QA & Automation Testing") {
        options = ["QA Engineer", "Automation Engineer", "Test Lead"];
    } else if (department === "Networking") {
        options = ["Network Engineer", "System Administrator"];
    } else if (department === "HR Team") {
        options = ["HR Executive", "HR Manager", "Recruiter"];
    } else if (department === "Security") {
        options = ["Security Officer", "Security Analyst"];
    } else if (department === "Sales & Marketing") {
        options = ["Sales Executive", "Marketing Manager"];
    }

    options.forEach(function (designationValue) {
        const option = document.createElement("option");
        option.value = designationValue;
        option.textContent = designationValue;
        designation.appendChild(option);
    });
}



function editRecord(id){

    window.location.href=`/edit-record?id=${id}`;
}



function deleteRecordById(id) {



    Swal.fire({
        title: 'Are you sure?',
        text: "You won't be able to revert this!",
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#3085d6',
        cancelButtonColor: '#d33',
        confirmButtonText: 'Yes, delete it!'
    }).then((result) => {
        if (result.isConfirmed) {
            // Redirect to the deletion URL if confirmed
            window.location.href = `/deleteRecord-byId?id=${id}`;
        }
    });
}

function approved(id,type) {



    Swal.fire({
        title: 'Are you sure?',
        text: "Do You want "+type,
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#3085d6',
        cancelButtonColor: '#d33',
        confirmButtonText: 'Yes'
    }).then((result) => {
        if (result.isConfirmed) {
            // Redirect to the deletion URL if confirmed
            window.location.href = `/approve-byId?id=${id}&type=${type}`;
        }
    });

}

function editRecord(id){
    window.location.href=`/edit-record?id=${id}`;
}

function deleteRecordById(id) {
    Swal.fire({
        title: "Are you sure?",
        text: "You won't be able to revert this!",
        icon: "warning",
        showCancelButton: true,
        confirmButtonColor: "#d33",
        cancelButtonColor: "#3085d6",
        confirmButtonText: "Yes, delete it!",
        cancelButtonText: "Cancel"
    }).then((result) => {
        if (result.isConfirmed) {
            window.location.href = `/deleteRecordById?id=${id}`;
        }
    });
}

function approved(id,type) {
    Swal.fire({
        title: "Are you sure?",
        text: "Do you want to "+type,
        icon: "warning",
        showCancelButton: true,
        confirmButtonColor: "#d33",
        cancelButtonColor: "#3085d6",
        confirmButtonText: "Yes",
        cancelButtonText: "Cancel"
    }).then((result) => {
        if (result.isConfirmed) {
            window.location.href = `/approveById?id=${id}&type=${type}`;
        }
    });
}









