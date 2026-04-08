document.getElementById("loginBtn").addEventListener("click", login);
document.getElementById("memberBtn").addEventListener("click", callMember);
document.getElementById("adminBtn").addEventListener("click", callAdmin);
function login(){
	const username = document.querySelector("#username").value;
	const password = document.querySelector("#password").value;
	
	fetch('/login', {
	  method: 'POST',
	  headers: {
	    'Content-Type': 'application/json'
	  },
	  body: JSON.stringify({
	    username: username,
	    password: password
	  })
	})
	.then(response => response.json())
	.then(data => {
		console.log('Success: ',data);
		localStorage.setItem('accessToken',data.token);
	})
	.catch(error => {
		console.error('로그인 실패:', error);
		document.getElementById("result").innerText = "로그인 요청 중 오류 발생";
	});
}

const token = localStorage.getItem('accessToken');

fetch('/api/member/mypage', {
  method: 'GET',
  headers: {
    'Authorization': 'Bearer ' + token
  }
})

function callMember() {
    const token = localStorage.getItem("accessToken");

    fetch("/api/member/mypage", {
        method: "GET",
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(response => response.json())
    .then(data => {
        console.log("멤버 응답:", data);
        document.getElementById("result").innerText = data.message;
    })
    .catch(error => {
        console.error("멤버 요청 오류:", error);
        document.getElementById("result").innerText = "멤버 요청 중 오류 발생";
    });
}

function callAdmin() {
    const token = localStorage.getItem("accessToken");

    fetch("/api/admin/dashboard", {
        method: "GET",
        headers: {
            "Authorization": "Bearer " + token
        }
    })
    .then(response => response.json())
    .then(data => {
        console.log("관리자 응답:", data);
        document.getElementById("result").innerText = data.message;
    })
    .catch(error => {
        console.error("관리자 요청 오류:", error);
        document.getElementById("result").innerText = "관리자 요청 중 오류 발생";
    });
}