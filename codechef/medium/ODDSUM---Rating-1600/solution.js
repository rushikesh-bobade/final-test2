
const fs = require('fs');

const input = fs.readFileSync(0, 'utf8').trim().split(/\s+/);

let t = Number(input[0]);
let idx = 1;

let result = [];

while (t--) {
    let n = BigInt(input[idx++]);

    let ans = (n - 1n) * (n - 2n) + 1n;

    result.push(ans.toString());
}

console.log(result.join('\n'));
