const fs = require('fs');
const path = require('path');

const targetDir = 'C:/Users/赵港浩/.qclaw/workspace/GradeAnalysisSystem';
const outputFile = 'C:/Users/赵港浩/.qclaw/workspace/GradeAnalysisSystem/dir_output.txt';

let output = [];

function listDir(dir, prefix = '') {
    try {
        const items = fs.readdirSync(dir);
        items.forEach(item => {
            const fullPath = path.join(dir, item);
            try {
                const stats = fs.statSync(fullPath);
                if (stats.isDirectory()) {
                    output.push(prefix + '[DIR] ' + item);
                    listDir(fullPath, prefix + '  ');
                } else {
                    output.push(prefix + '[FILE] ' + item);
                }
            } catch(e) {
                output.push(prefix + '[ERROR] ' + item + ': ' + e.message);
            }
        });
    } catch (e) {
        output.push('Error: ' + e.message);
    }
}

if (fs.existsSync(targetDir)) {
    output.push('=== GradeAnalysisSystem Directory ===');
    listDir(targetDir);
    fs.writeFileSync(outputFile, output.join('\n'), 'utf8');
} else {
    fs.writeFileSync(outputFile, 'Directory does not exist: ' + targetDir, 'utf8');
}
