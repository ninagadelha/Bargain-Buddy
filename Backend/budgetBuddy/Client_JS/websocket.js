var ws;

function connectMessage() {
    var username = document.getElementById("username").value;
    var wsserver = document.getElementById("wsserver").value;
    var url = wsserver + username;
    //var url = "ws://echo.websocket.org";

    ws = new WebSocket(url);

    ws.onmessage = function(event) { // Called when client receives a message from the server
        console.log(event.data);

        // display on browser
        var log = document.getElementById("log");
        log.innerHTML += "message from server: " + event.data + "\n";
    };

    ws.onopen = function(event) { // called when connection is opened
        var log = document.getElementById("log");
        log.innerHTML += "Connected to " + event.currentTarget.url + "\n";
    };
}


function connectPost() {
    var username = document.getElementById("username").value;
    var wsserver = document.getElementById("wspostserver").value;
    var log = document.getElementById("log");
    log.innerHTML += "Username: " + username + "wsserver: " + wsserver + "\n"; // Debugging username

    var url = wsserver + username;
    //var url = "ws://echo.websocket.org";

    ws = new WebSocket(url);

    ws.onmessage = function(event) { // Called when client receives a message from the server
        console.log(event.data);

        // display on browser
        var log = document.getElementById("log");
        log.innerHTML += "message from server: " + event.data + "\n";
    };

    ws.onopen = function(event) { // called when connection is opened
        var log = document.getElementById("log");
        log.innerHTML += "Connected to " + event.currentTarget.url + "\n";
    };
}

function sendMessage() {  // this is how to send messages
    var content = document.getElementById("msg").value;
    ws.send(content);
}

function sendComment() {  // this is how to send messages
    var content = document.getElementById("comment").value

    //Hardcoded for now because Frontend will manage the ids and usernames
    const data = {
        action: "comment",
        postId: 1,
        userId: 2,
        comment: content
    };
    ws.send(JSON.stringify(data));
}

function likePost(){
    //don't need content
    const data = {
        action: "like",
        postId: 1,
        userId: 3
    };
    ws.send(JSON.stringify(data));
}