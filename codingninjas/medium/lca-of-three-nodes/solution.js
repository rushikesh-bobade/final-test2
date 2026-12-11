function lcaOfThreeNodes(parent, depth, n1, n2, n3) {
    // Store all ancestors of node1
    let ancestors = new Set();

    let curr = n1;

    while (curr !== null) {
        ancestors.add(curr);
        curr = parent.get(curr);
    }

    // Find LCA of node1 and node2
    curr = n2;

    while (!ancestors.has(curr)) {
        curr = parent.get(curr);
    }

    let lca12 = curr;

    // Store ancestors of lca12
    ancestors.clear();

    curr = lca12;

    while (curr !== null) {
        ancestors.add(curr);
        curr = parent.get(curr);
    }

    // Find LCA of lca12 and node3
    curr = n3;

    while (!ancestors.has(curr)) {
        curr = parent.get(curr);
    }

    return curr;
}

process.stdin.resume();
process.stdin.setEncoding('ascii');

var input_stdin = "";
var input_stdin_array = "";
var input_currentline = 0;

process.stdin.on('data', function (data) {
    input_stdin += data;
});

process.stdin.on('end', function () {
    input_stdin_array = input_stdin.trim().split("\n");
    main();
});

function readLine() {
    return input_stdin_array[input_currentline++];
}

function main() {
    let t = parseInt(readLine().trim());
    let output = [];

    while (t--) {
        let targets = readLine().trim().split(/\s+/).map(Number);

        let n1 = targets[0];
        let n2 = targets[1];
        let n3 = targets[2];

        let arr = readLine().trim().split(/\s+/).map(Number);

        let parent = new Map();
        let depth = new Map();

        let queue = [];
        let idx = 0;

        let root = arr[0];

        queue.push(root);
        parent.set(root, null);
        depth.set(root, 0);

        let pos = 1;

        while (idx < queue.length && pos < arr.length) {
            let node = queue[idx++];

            // Left child
            if (pos < arr.length && arr[pos] !== -1) {
                let left = arr[pos];

                parent.set(left, node);
                depth.set(left, depth.get(node) + 1);
                queue.push(left);
            }
            pos++;

            // Right child
            if (pos < arr.length && arr[pos] !== -1) {
                let right = arr[pos];

                parent.set(right, node);
                depth.set(right, depth.get(node) + 1);
                queue.push(right);
            }
            pos++;
        }

        let ans = lcaOfThreeNodes(
            parent, depth, n1, n2, n3
        );

        output.push(ans);
    }

    console.log(output.join('\n'));
}